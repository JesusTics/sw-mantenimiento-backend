package com.jesustics.plantilla.dto.request;

import lombok.Data;

import java.util.List;

@Data
public class RespuestaAlumnoRequest {

    private Long grupoMateriaDocenteId;
    private List<Respuesta> respuestas;

    @Data
    public static class Respuesta {
        private Long preguntaId;
        private Long opcionRespuestaId;
        private String comentario;
    }
}
