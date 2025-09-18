package com.jesustics.plantilla.repository;

import com.jesustics.plantilla.model.Grupo;
import com.jesustics.plantilla.model.Materia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface GrupoRepository extends JpaRepository<Grupo, Long> {
    Optional<Grupo> findById(Long id);

    Optional<Grupo> findByNombre(String nombre);

    Optional<List<Grupo>> findAllByDocente_Id(Long docenteId);
}
