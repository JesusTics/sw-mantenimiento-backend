package com.jesustics.plantilla.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(unique = true)
    private RoleName name;

    @Column
    private String showName;

    public enum RoleName {
        ROLE_ADMIN,
        ROLE_DIRECTOR,
        ROLE_PROFESOR
    }
}
