package com.jesustics.plantilla.dto.request;

import lombok.Data;

import java.util.List;

@Data
public class FormularioRespuestasRequest {
    private List<PreguntaYRespuestaRequest> preguntaYRespuesta;
    private String materiaClave;
}
