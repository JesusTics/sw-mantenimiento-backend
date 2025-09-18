package com.jesustics.plantilla.controller;

import com.jesustics.plantilla.dto.dto.MateriaYPromedioDTO;
import com.jesustics.plantilla.dto.response.DashboardDocenteResponse;
import com.jesustics.plantilla.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/informationByDocente/{id}")
    public ResponseEntity<?> getAllInformactionDashboardByDocente(@PathVariable("id") Long id) {
        Integer totalMaterias = dashboardService.getTotalMateriasByDocente(id);
        Integer totalEncuestasContestadas = dashboardService.getTotalEncuestasContestadas(id);
        Double promedioGeneralDocente = dashboardService.getPromedioGeneralByDocente(id);
        List<MateriaYPromedioDTO> materiaYPromedioResponses = dashboardService.getPromedioPorGrupo(id);

        return ResponseEntity.ok(new DashboardDocenteResponse(
                totalMaterias,
                totalEncuestasContestadas,
                promedioGeneralDocente,
                materiaYPromedioResponses,
                "Informacion del dashboard por docente",
                true
        ));
    }
}
