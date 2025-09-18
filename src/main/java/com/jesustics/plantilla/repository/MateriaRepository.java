package com.jesustics.plantilla.repository;

import com.jesustics.plantilla.model.Materia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MateriaRepository extends JpaRepository<Materia, Long> {
    Optional<Materia> findById(Long id);
    Optional<Materia> findByClave(String clave);
}
