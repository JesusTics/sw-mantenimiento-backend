package com.jesustics.plantilla.controller;

import com.jesustics.plantilla.model.AlumnoGrupo;
import com.jesustics.plantilla.model.Grupo;
import com.jesustics.plantilla.model.User;
import com.jesustics.plantilla.repository.GrupoRepository;
import com.jesustics.plantilla.repository.UserRepository;
import com.jesustics.plantilla.service.JasperService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/reporte")
@RequiredArgsConstructor
public class ReportesController {

    private final JasperService jasperService;
    private final GrupoRepository grupoRepository;
    private final UserRepository userRepository;

    @GetMapping("/evaluacion-alumnos/{idDocente}")
    public ResponseEntity<byte[]> generateEvaluacionAlumnosByDocente(@PathVariable("idDocente") Long idDocente) {

        // Buscar al docente
        User docente = userRepository.findFirstById(idDocente).orElseThrow(() -> new RuntimeException("Error al obtener la informacion del docente"));

        // Buscar los grupos del docente
        List<Grupo> grupos = grupoRepository.findAllByDocente_Id(idDocente)
                .orElseThrow(() -> new RuntimeException("Error al obtener los grupos del docente"));

        // Llamas al servicio
        byte[] pdfBytes = jasperService.generateEvaluacionAlumnosReport(grupos, docente);

        // Devuelves como respuesta HTTP
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=EvaluacionAlumnos_" + idDocente + ".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdfBytes);
    }
}
