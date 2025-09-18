package com.jesustics.plantilla.repository;

import com.jesustics.plantilla.model.Alumno;
import com.jesustics.plantilla.model.AlumnoGrupo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface AlumnoGrupoRepository extends JpaRepository<AlumnoGrupo, Long> {
    Optional<AlumnoGrupo> findById(Long id);
//    Optional<List<AlumnoGrupo>> findAllByAlumno_Id(Long id);
    List<AlumnoGrupo> findAllByAlumno(Alumno alumno);

    Optional<AlumnoGrupo> findByAlumno_NumeroControlAndGrupo_Id(String alumnoNumeroControl, Long grupoId);

    @Query(value = """
        SELECT ag.* FROM tbl_alumno_grupo ag
        JOIN tbl_alumno a ON ag.alumno_id = a.id
        JOIN tbl_grupo g ON ag.grupo_id = g.id
        WHERE a.numero_control = :alumnoNumeroControl AND g.materia_id != 0
        """, nativeQuery = true)
    List<AlumnoGrupo> findAllByAlumno_NumeroControl(@Param("alumnoNumeroControl") String alumnoNumeroControl);
}
