package com.jesustics.plantilla.dto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class MateriaDocenteDTO {
    private Long materiaId;
    private String nombreMateria;
    private Integer materiaInscritos;
    private String materiaClave;
    private String docenteNombre;
}
