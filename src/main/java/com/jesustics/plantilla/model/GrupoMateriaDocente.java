package com.jesustics.plantilla.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tblGrupoMateriaDocente")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GrupoMateriaDocente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Docente (relacionado con User)
    @ManyToOne
    @JoinColumn(name = "docente_id", nullable = false)
    private User docente;

    @ManyToOne
    @JoinColumn(name = "materia_id", nullable = false)
    private Materia materia;

    @ManyToOne
    @JoinColumn(name = "grupo_id", nullable = false)
    private Grupo grupo;

    // Periodo o ciclo escolar (opcional pero recomendado)
    @Column(nullable = false)
    private String periodo; // Ej: "2024-2", "2025-1"

    // Relación opcional con formulario (más adelante)
    @ManyToOne
    @JoinColumn(name = "formulario_id")
    private Formulario formulario;
}
