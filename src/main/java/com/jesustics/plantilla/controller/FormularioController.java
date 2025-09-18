package com.jesustics.plantilla.controller;

import com.jesustics.plantilla.dto.dto.*;
import com.jesustics.plantilla.dto.response.DataResponse;
import com.jesustics.plantilla.model.*;
import com.jesustics.plantilla.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/formulario")
@RequiredArgsConstructor
public class FormularioController {

    private final FormularioRepository formularioRepository;
    private final MateriaRepository materiaRepository;
    private final GrupoMateriaDocenteRepository grupoMateriaDocenteRepository;
    private final GrupoRepository grupoRepository;
    private final OpcionRespuestaRepository opcionRespuestaRepository;
    private final UserRepository userRepository;

    @GetMapping("/activo")
    public ResponseEntity<?> getAllForms() {

        try {
            Formulario formulario = formularioRepository.findByActivoTrue().orElseThrow();
            return ResponseEntity.ok(new DataResponse<>(true, formulario, ""));
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @GetMapping("/por-docente")
    public ResponseEntity<?> getFormularioPorDocenteYMateria(
            @RequestParam("claveMateria") String claveMateria,
            @RequestParam("docenteId") Long docenteId
    ) {
        try {
            Materia materia = materiaRepository.findByClave(claveMateria)
                    .orElseThrow(() -> new RuntimeException("Materia no encontrada"));

            List<GrupoMateriaDocente> relaciones = grupoMateriaDocenteRepository
                    .findByMateriaIdAndDocenteId(materia.getId(), docenteId);

            if (relaciones.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new DataResponse<>(false, null, "No se encontró una relación con esa materia y docente"));
            }

            Formulario formulario = relaciones.stream()
                    .map(GrupoMateriaDocente::getFormulario)
                    .filter(f -> f != null)
                    .findFirst()
                    .orElseGet(() -> formularioRepository.findByActivoTrue().orElse(null));

            if (formulario == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new DataResponse<>(false, null, "No se encontró formulario disponible"));
            }

            // Obtener opciones de respuesta
            List<OpcionRespuestaDTO> opcionesDTO = opcionRespuestaRepository.findAll().stream()
                    .map(o -> new OpcionRespuestaDTO(o.getId(), o.getValor(), o.getDescripcion()))
                    .toList();

            // Agrupar preguntas por aspecto evaluado
            Map<AspectoEvaluado, List<Pregunta>> agrupado = formulario.getPreguntas().stream()
                    .collect(Collectors.groupingBy(Pregunta::getAspectoEvaluado));

            // Construir DTOs
            List<AspectoEvaluadoDTO> aspectosDTO = agrupado.entrySet().stream()
                    .map(entry -> {
                        AspectoEvaluado aspecto = entry.getKey();
                        List<PreguntaDTO> preguntas = entry.getValue().stream()
                                .map(p -> new PreguntaDTO(p.getId(), p.getTexto(), opcionesDTO))
                                .toList();
                        return new AspectoEvaluadoDTO(aspecto.getId(), aspecto.getNombre(), preguntas);
                    })
                    .toList();


            //Obtencion informacion del docente
            User user = userRepository.findFirstById(docenteId).orElse(null);
            DocenteInformationDTO docenteInformationDTO = new DocenteInformationDTO(user.getNombre(), "");
            GrupoMateriaDocente grupoMateriaDocente = grupoMateriaDocenteRepository.findByMateriaIdAndDocenteId(materia.getId(), docenteId).get(0);
            Grupo grupo = grupoMateriaDocente.getGrupo();
            //Obtencion de la informacion de la materia
            MateriaAndGrupoInformationDTO materiaAndGrupoInformationDTO = new MateriaAndGrupoInformationDTO(
                    materia.getNombre(),
                    materia.getClave(),
                    grupo.getNombre(),
                    grupo.getNombre(),
                    grupo.getId()
            );

            FormularioCompletoDTO responseDTO = new FormularioCompletoDTO(
                    formulario.getId(),
                    formulario.getNombre(),
                    aspectosDTO,
                    docenteInformationDTO,
                    materiaAndGrupoInformationDTO
            );

            return ResponseEntity.ok(new DataResponse<>(true, responseDTO, ""));

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new DataResponse<>(false, null, "Error al buscar formulario"));
        }
    }

    @GetMapping("/por-grupo")
    public ResponseEntity<?> getFormularioPorDocenteYMateria(
            @RequestParam("claveGrupo") String claveGrupo
    ) {
        try {
            Grupo grupo = grupoRepository.findByNombre(claveGrupo).orElseThrow(() -> new RuntimeException("Grupo no encontrado"));

            Materia materia = grupo.getMateria();

            Formulario formulario = grupo.getFormulario();

            if (formulario == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new DataResponse<>(false, null, "No se encontró formulario disponible"));
            }

            // Obtener opciones de respuesta
            List<OpcionRespuestaDTO> opcionesDTO = opcionRespuestaRepository.findAll().stream()
                    .map(o -> new OpcionRespuestaDTO(o.getId(), o.getValor(), o.getDescripcion()))
                    .toList();

            // Agrupar preguntas por aspecto evaluado
            Map<AspectoEvaluado, List<Pregunta>> agrupado = formulario.getPreguntas().stream()
                    .collect(Collectors.groupingBy(Pregunta::getAspectoEvaluado));

            // Construir DTOs
            List<AspectoEvaluadoDTO> aspectosDTO = agrupado.entrySet().stream()
                    .map(entry -> {
                        AspectoEvaluado aspecto = entry.getKey();
                        List<PreguntaDTO> preguntas = entry.getValue().stream()
                                .map(p -> new PreguntaDTO(p.getId(), p.getTexto(), opcionesDTO))
                                .toList();
                        return new AspectoEvaluadoDTO(aspecto.getId(), aspecto.getNombre(), preguntas);
                    })
                    .toList();


            //Obtencion informacion del docente
//            User user = userRepository.findFirstById(docenteId).orElse(null);
            User user = grupo.getDocente();
            DocenteInformationDTO docenteInformationDTO = new DocenteInformationDTO(user.getNombre(), user.getFotoUser());
//            GrupoMateriaDocente grupoMateriaDocente = grupoMateriaDocenteRepository.findByMateriaIdAndDocenteId(materia.getId(), docenteId).get(0);
//            Grupo grupo = grupoMateriaDocente.getGrupo();
            //Obtencion de la informacion de la materia
            MateriaAndGrupoInformationDTO materiaAndGrupoInformationDTO = new MateriaAndGrupoInformationDTO(
                    materia.getNombre(),
                    materia.getClave(),
                    grupo.getNombre(),
                    grupo.getNombre(),
                    grupo.getId()
            );

            FormularioCompletoDTO responseDTO = new FormularioCompletoDTO(
                    formulario.getId(),
                    formulario.getNombre(),
                    aspectosDTO,
                    docenteInformationDTO,
                    materiaAndGrupoInformationDTO
            );

            return ResponseEntity.ok(new DataResponse<>(true, responseDTO, ""));

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new DataResponse<>(false, null, "Error al buscar formulario"));
        }
    }
}
