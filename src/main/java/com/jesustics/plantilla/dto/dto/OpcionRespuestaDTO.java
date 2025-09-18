package com.jesustics.plantilla.dto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OpcionRespuestaDTO {
    private Long id;
    private int valor;
    private String descripcion;
}
