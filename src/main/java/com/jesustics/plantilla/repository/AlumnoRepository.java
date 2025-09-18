package com.jesustics.plantilla.repository;

import com.jesustics.plantilla.model.Alumno;
import com.jesustics.plantilla.model.Materia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AlumnoRepository extends JpaRepository<Alumno, Long> {
    Optional<Alumno> findById(Long id);
    Optional<Alumno> findByNumeroControl(String numeroControl);
}
