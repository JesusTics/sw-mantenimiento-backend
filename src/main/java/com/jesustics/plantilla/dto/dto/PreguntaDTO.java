package com.jesustics.plantilla.dto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
@AllArgsConstructor
@Getter
@Setter
public class PreguntaDTO {
    private Long id;
    private String texto;
    private List<OpcionRespuestaDTO> opciones;
}
