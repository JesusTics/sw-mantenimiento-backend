package com.jesustics.plantilla.dto.request;

import lombok.Data;

import java.util.List;

@Data
public class GuardarRespuestasRequest {

    private Long grupoMateriaDocenteId;

    private List<RespuestaDTO> respuestas;

    private String alumnoNumControl;

    @Data
    public static class RespuestaDTO {
        private Long preguntaId;
        private Long opcionRespuestaId;
        private String comentario; // opcional
    }
}
