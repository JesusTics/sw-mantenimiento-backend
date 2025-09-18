package com.jesustics.plantilla.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "tblAspectoEvaluado")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class AspectoEvaluado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre; // Ej: "Dominio de la materia", "Planeación", etc.

    @OneToMany(mappedBy = "aspectoEvaluado", fetch = FetchType.LAZY)
    private List<Pregunta> preguntas;
}
