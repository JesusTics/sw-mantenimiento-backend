package com.jesustics.plantilla.dto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MateriaAndGrupoInformationDTO {
    private String nombreMateria;
    private String claveMateria;
    private String nombreGrupo;
    private String claveGrupo;
    private Long grupoId;
}
