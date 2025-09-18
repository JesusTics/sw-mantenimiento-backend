package com.jesustics.plantilla.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tblMateria")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Materia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String clave;

    @Column(nullable = false)
    private String nombre;
}
