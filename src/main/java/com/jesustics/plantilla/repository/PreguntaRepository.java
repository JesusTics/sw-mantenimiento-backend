package com.jesustics.plantilla.repository;

import com.jesustics.plantilla.model.Pregunta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PreguntaRepository extends JpaRepository<Pregunta, Long> {
    Optional<Pregunta> findById(Long id);
}
