package com.jesustics.plantilla.dto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class AspectoEvaluadoDTO {
    private Long id;
    private String nombre;
    private List<PreguntaDTO> preguntas;
}
