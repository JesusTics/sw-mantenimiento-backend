package com.jesustics.plantilla.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tblOpcionRespuesta")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OpcionRespuesta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private int valor; // 1 a 5

    @Column(nullable = false, unique = true)
    private String descripcion; // Ej: "Muy mal", "Mal", "Bueno", "Muy bueno", "Excelente"
}
