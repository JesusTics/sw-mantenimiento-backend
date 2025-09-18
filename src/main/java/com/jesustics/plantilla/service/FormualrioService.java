package com.jesustics.plantilla.service;

import com.jesustics.plantilla.dto.request.FormularioRespuestasRequest;
import com.jesustics.plantilla.dto.request.PreguntaYRespuestaRequest;
import com.jesustics.plantilla.model.*;
import com.jesustics.plantilla.repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class FormualrioService {

//    private final FormularioRepository formularioRepository;
//    private final MateriaRepository materiaRepository;
//    private final RespuestaAlumnoRepository respuestaAlumnoRepository;
//    private final PreguntaRepository preguntaRepository;
//    private final RespuestaRepository respuestaRepository;
//
//    public List<Formulario> findAll() {
//        List<Formulario> forms = new ArrayList<>();
//        forms = formularioRepository.findAll();
//        return forms;
//    }
//
//    public Formulario getById(Long id) {
//        Optional<Formulario> formularioOpt = formularioRepository.findById(id);
//        return formularioOpt.orElse(null);
//    }
//
//    public Materia getByMateriaClave(String clave) {
//        Materia materia = materiaRepository.findByClave(clave).orElse(null);
//        return materia;
//    }
//
//    @Transactional
//    public void saveAnswers(FormularioRespuestasRequest request) {
//        Materia materia = materiaRepository.findByClave(request.getMateriaClave())
//                .orElseThrow(() -> new IllegalArgumentException("Materia no encontrada con clave: " + request.getMateriaClave()));
//
//        String claveGrupo = Optional.ofNullable(materia.getGroup())
//                .map(grupo -> grupo.getClave())
//                .orElseThrow(() -> new IllegalStateException("La materia no tiene grupo asociado"));
//
//        List<RespuestaAlumno> respuestasAlumno = new ArrayList<>();
//
//        for (PreguntaYRespuestaRequest respuestaRequest : request.getPreguntaYRespuesta()) {
//            Pregunta pregunta = preguntaRepository.findById(respuestaRequest.getPreguntaId())
//                    .orElseThrow(() -> new IllegalArgumentException("Pregunta no encontrada con ID: " + respuestaRequest.getPreguntaId()));
//
//            Respuesta respuesta = respuestaRepository.findById(respuestaRequest.getRespuestaId())
//                    .orElseThrow(() -> new IllegalArgumentException("Respuesta no encontrada con ID: " + respuestaRequest.getRespuestaId()));
//
//            // Validar que la respuesta pertenece a la pregunta
//            if (!respuesta.getPregunta().getId().equals(pregunta.getId())) {
//                throw new IllegalArgumentException("La respuesta no pertenece a la pregunta indicada");
//            }
//
//            RespuestaAlumno nuevaRespuesta = RespuestaAlumno.builder()
//                    .claveGrupo(claveGrupo)
//                    .pregunta(pregunta)
//                    .respuesta(respuesta)
//                    .materia(materia)
//                    .build();
//
//            respuestasAlumno.add(nuevaRespuesta);
//        }
//
//        respuestaAlumnoRepository.saveAll(respuestasAlumno);
//    }


}
