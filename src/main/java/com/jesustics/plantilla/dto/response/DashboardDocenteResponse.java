package com.jesustics.plantilla.dto.response;

import com.jesustics.plantilla.dto.dto.MateriaYPromedioDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashboardDocenteResponse {

    private Integer totalMaterias;
    private Integer totalEncuestasContestadas;
    private Double promedioGeneralDocente;
    private List<MateriaYPromedioDTO> materiaYPromedioResponses;
    private String message;
    private Boolean success;
}
