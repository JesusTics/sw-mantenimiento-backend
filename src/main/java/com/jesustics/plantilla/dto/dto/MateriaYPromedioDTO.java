package com.jesustics.plantilla.dto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MateriaYPromedioDTO {

    private Long grupoId;
    private String grupoNombre;
    private Long materiaId;
    private String materiaNombre;
    private Double promedio;
}
