package com.jesustics.plantilla.service;

import com.jesustics.plantilla.dto.dto.MateriaYPromedioDTO;
import com.jesustics.plantilla.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final RespuestaAlumnoRepository respuestaAlumnoRepository;

    public Integer getTotalMateriasByDocente(Long docenteId) {
        return respuestaAlumnoRepository.getTotalMateriasByDocente(docenteId);
    }

    public Integer getTotalEncuestasContestadas(Long docenteId) {
        return respuestaAlumnoRepository.getTotalEncuestasContestadasByDocente(docenteId);
    }

    public Double getPromedioGeneralByDocente(Long docenteId) {
        return respuestaAlumnoRepository.getPromedioGeneralByDocente(docenteId);
    }

    public List<MateriaYPromedioDTO> getPromedioPorGrupo(Long docenteId) {
        List<Object[]> rows = respuestaAlumnoRepository.getPromedioPorGrupoAndMateria(docenteId);

        return rows.stream()
                .map(row -> new MateriaYPromedioDTO(
                        ((Number) row[0]).longValue(),       // grupoId
                        (String) row[1],                     // grupoNombre
                        ((Number) row[2]).longValue(),       // materiaId
                        (String) row[3],                     // materiaNombre
                        ((Number) row[4]).doubleValue()      // promedio
                ))
                .collect(Collectors.toList());
    }

}
