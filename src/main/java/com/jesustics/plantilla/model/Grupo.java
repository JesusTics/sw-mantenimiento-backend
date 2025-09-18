package com.jesustics.plantilla.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tblGrupo")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Grupo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre; // Ej: 3A

    @ManyToOne
    @JoinColumn(name = "carrera_id", nullable = false)
    private Carrera carrera;

    @ManyToOne
    @JoinColumn(name = "docente_id", nullable = false)
    @JsonBackReference
    private User docente;

    @ManyToOne
    @JoinColumn(name = "materia_id", nullable = false)
    private Materia materia;

    // Relación opcional con formulario (más adelante)
    @ManyToOne
    @JoinColumn(name = "formulario_id")
    private Formulario formulario;

    @Column(nullable = false)
    private Integer alumnosInscritos;
}
