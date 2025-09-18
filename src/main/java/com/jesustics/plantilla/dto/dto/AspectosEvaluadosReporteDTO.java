package com.jesustics.plantilla.dto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AspectosEvaluadosReporteDTO {
    private String aspectoEvaluado;
    private String puntajeValor;
    private String puntajeTexto;
    private Double promedio;
    private String letraAspecto;
}
