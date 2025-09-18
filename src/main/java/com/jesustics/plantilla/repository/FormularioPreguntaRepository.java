package com.jesustics.plantilla.repository;

import com.jesustics.plantilla.model.FormularioPregunta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FormularioPreguntaRepository extends JpaRepository<FormularioPregunta, Long> {
    Optional<FormularioPregunta> findById(Long id);
}
