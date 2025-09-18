package com.jesustics.plantilla.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "tblAlumno")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Alumno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String numeroControl;  // ejemplo: 201061034

    @Column(nullable = false)
    private String nombre;

    @ManyToMany
    @JoinTable(
            name = "tblAlumnoGrupo",
            joinColumns = @JoinColumn(name = "alumno_id"),
            inverseJoinColumns = @JoinColumn(name = "grupo_id")
    )
    private Set<Grupo> grupos;  // relación con los grupos
}
