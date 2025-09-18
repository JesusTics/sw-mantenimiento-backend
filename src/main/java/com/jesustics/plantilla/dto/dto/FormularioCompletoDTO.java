package com.jesustics.plantilla.dto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class FormularioCompletoDTO {
    private Long id;
    private String nombre;
    private List<AspectoEvaluadoDTO> aspectos;
    private DocenteInformationDTO docenteInformationDTO;
    private MateriaAndGrupoInformationDTO materiaAndGrupoInformationDTO;
}
