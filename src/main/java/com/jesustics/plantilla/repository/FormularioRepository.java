package com.jesustics.plantilla.repository;

import com.jesustics.plantilla.model.Formulario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FormularioRepository extends JpaRepository<Formulario, Long> {
    Optional<Formulario> findById(Long id);

    Optional<Formulario> findByActivoTrue();
}
