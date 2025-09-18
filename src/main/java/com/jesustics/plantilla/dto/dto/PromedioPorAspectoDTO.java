package com.jesustics.plantilla.dto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PromedioPorAspectoDTO {
    private Long aspectoId;
    private String aspectoNombre;
    private Double promedio;
}
