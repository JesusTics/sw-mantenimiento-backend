package com.jesustics.plantilla.repository;

import com.jesustics.plantilla.model.Grupo;
import com.jesustics.plantilla.model.GrupoMateriaDocente;
import com.jesustics.plantilla.model.Materia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface GrupoMateriaDocenteRepository extends JpaRepository<GrupoMateriaDocente, Long> {
    Optional<GrupoMateriaDocente> findById(Long id);

    List<GrupoMateriaDocente> findByMateriaIdAndDocenteId(Long materiaId, Long docenteId);

    Optional<GrupoMateriaDocente> findByGrupo_Id(Long grupoId);



}
