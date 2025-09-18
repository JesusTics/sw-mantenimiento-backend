package com.jesustics.plantilla.dto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class EvaluacionAlumnoDTO {
    private String materiaNombre;
    private String materiaClave;
    private String grupoClave;
    private Integer inscritos;
    private Integer evaluados;
    private String porcentajeEvaluados;
}
