package com.jesustics.plantilla.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "tblPregunta")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Pregunta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String texto;

    @ManyToOne
    @JoinColumn(name = "formulario_id", nullable = false)
    @JsonBackReference
    private Formulario formulario;

    @ManyToOne
    @JoinColumn(name = "aspecto_id", nullable = false)
    @JsonBackReference
    private AspectoEvaluado aspectoEvaluado;
}
