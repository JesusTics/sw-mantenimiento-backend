package com.jesustics.plantilla.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tblCarrera")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Carrera {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String clave;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private Integer cantidadAlumnos;
}
