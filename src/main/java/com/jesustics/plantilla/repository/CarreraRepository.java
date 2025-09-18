package com.jesustics.plantilla.repository;

import com.jesustics.plantilla.model.Carrera;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CarreraRepository extends JpaRepository<Carrera, Long> {
    Optional<Carrera> findById(Long id);
}
