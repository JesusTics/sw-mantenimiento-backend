package com.jesustics.plantilla.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "tblFormulario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Formulario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre; // Ej: "Formulario General"

    @Column(nullable = false)
    private boolean activo; // Solo uno activo por ahora

    @OneToMany(mappedBy = "formulario", fetch = FetchType.LAZY)
    private List<Pregunta> preguntas;
}
