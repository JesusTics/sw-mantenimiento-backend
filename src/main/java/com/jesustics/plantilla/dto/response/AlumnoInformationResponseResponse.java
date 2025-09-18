package com.jesustics.plantilla.dto.response;

import com.jesustics.plantilla.model.Materia;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AlumnoInformationResponseResponse {
    private String numeroControl;
    private String nombre;
    private List<GrupoAndMateriFromAlumno> materias;

    @Data
    public static class GrupoAndMateriFromAlumno {
        private String claveGrupo;
        private String nombreMateria;
        private Boolean contestado;
    }
}
