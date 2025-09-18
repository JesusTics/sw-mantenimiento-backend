package com.jesustics.plantilla.controller;

import com.jesustics.plantilla.dto.dto.*;
import com.jesustics.plantilla.dto.response.AlumnoInformationResponseResponse;
import com.jesustics.plantilla.dto.response.DataResponse;
import com.jesustics.plantilla.model.*;
import com.jesustics.plantilla.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/alumno")
@RequiredArgsConstructor
public class AlumnoController {

    private final AlumnoRepository alumnoRepository;
    private final AlumnoGrupoRepository alumnoGrupoRepository;

    @GetMapping("/{numControl}")
    public ResponseEntity<?> getAlumnoByNumControl(@PathVariable("numControl") String numControl) {
        try {
            // Buscar al alumno por número de control
            Alumno alumno = alumnoRepository.findByNumeroControl(numControl)
                    .orElseThrow(() -> new RuntimeException("Alumno no encontrado"));

//            // Buscar los AlumnoGrupo del alumno
//            List<AlumnoGrupo> gruposDeAlumno = alumnoGrupoRepository.findAllByAlumno_Id(alumno.getId())
//                    .orElseThrow(() -> new RuntimeException("Alumno no encontrado en grupos"));

            List<AlumnoGrupo> gruposDeAlumno = alumnoGrupoRepository.findAllByAlumno_NumeroControl(numControl);

            // Preparar respuesta
            AlumnoInformationResponseResponse alumnoResponse = new AlumnoInformationResponseResponse();
            alumnoResponse.setNumeroControl(numControl);
            alumnoResponse.setNombre(alumno.getNombre());

            List<AlumnoInformationResponseResponse.GrupoAndMateriFromAlumno> materias = new ArrayList<>();

            // Solo materias no contestadas
            for (AlumnoGrupo ag : gruposDeAlumno) {
                if (!ag.isContesto()) {
                    AlumnoInformationResponseResponse.GrupoAndMateriFromAlumno materia = new AlumnoInformationResponseResponse.GrupoAndMateriFromAlumno();
                    materia.setClaveGrupo(ag.getGrupo().getNombre());
                    materia.setNombreMateria(ag.getGrupo().getMateria().getNombre());
                    materia.setContestado(false);
                    materias.add(materia);
                }
            }

            alumnoResponse.setMaterias(materias);

            return ResponseEntity.ok(new DataResponse<>(true, alumnoResponse, "Alumno se encontró correctamente"));
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }


}
