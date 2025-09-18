package com.jesustics.plantilla.repository;

import com.jesustics.plantilla.model.AspectoEvaluado;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AspectoEvaluadoRepository extends JpaRepository<AspectoEvaluado, Long> {
    Optional<AspectoEvaluado> findById(Long id);
}
