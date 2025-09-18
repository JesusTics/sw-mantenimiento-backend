package com.jesustics.plantilla.controller;

import com.jesustics.plantilla.dto.request.GuardarRespuestasRequest;
import com.jesustics.plantilla.dto.request.RespuestaAlumnoRequest;
import com.jesustics.plantilla.dto.response.DataResponse;
import com.jesustics.plantilla.model.*;
import com.jesustics.plantilla.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/respuestas")
@RequiredArgsConstructor
public class RespuestaAlumnoController {

    private final GrupoMateriaDocenteRepository grupoMateriaDocenteRepository;
    private final PreguntaRepository preguntaRepository;
    private final OpcionRespuestaRepository opcionRespuestaRepository;
    private final RespuestaAlumnoRepository respuestaAlumnoRepository;
    private final GrupoRepository grupoRepository;
    private final AlumnoGrupoRepository alumnoGrupoRepository;

    @PostMapping
    public ResponseEntity<?> guardarRespuestas(@RequestBody GuardarRespuestasRequest request) {
        Optional<Grupo> optional = grupoRepository.findById(request.getGrupoMateriaDocenteId());


        if (optional.isEmpty()) {
            return ResponseEntity.badRequest().body(new DataResponse<>(false, null, "Error al guardar las respuestas del grupo."));
        }

        Grupo grupo = optional.get();

        for (GuardarRespuestasRequest.RespuestaDTO r : request.getRespuestas()) {
            Pregunta pregunta = preguntaRepository.findById(r.getPreguntaId())
                    .orElseThrow(() -> new RuntimeException("Pregunta no encontrada"));

            OpcionRespuesta opcion = opcionRespuestaRepository.findById(r.getOpcionRespuestaId())
                    .orElseThrow(() -> new RuntimeException("Opción de respuesta no encontrada"));

            AlumnoGrupo alumnoGrupo = alumnoGrupoRepository.findByAlumno_NumeroControlAndGrupo_Id(request.getAlumnoNumControl(), grupo.getId())
                    .orElseThrow(() -> new RuntimeException("Relacion del alumno no encontrada"));


            RespuestaAlumno respuesta = RespuestaAlumno.builder()
                    .grupo(grupo)
                    .pregunta(pregunta)
                    .opcionRespuesta(opcion)
                    .comentario(r.getComentario())
                    .build();

            System.out.println("Esta a punto de guardar la respuesta");
            System.out.println("Esta a punto de guardar la respuesta");
            System.out.println("Esta a punto de guardar la respuesta");


            respuestaAlumnoRepository.save(respuesta);

            /// Al final se va a guardar que el alumno si contesto la encuesta.
            alumnoGrupo.setContesto(true);
            alumnoGrupoRepository.save(alumnoGrupo);
        }

        return ResponseEntity.ok(new DataResponse<>(true, null, "Respuestas guardadas correctamente"));
    }
}
