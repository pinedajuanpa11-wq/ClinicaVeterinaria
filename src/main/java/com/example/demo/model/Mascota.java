package com.example.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(name = "Mascota")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Mascota
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_mascota;

    @NotBlank(message = "el nombre es obligatorio")
    @Column(nullable = false)
    private String nombre;

    @NotBlank(message = "la especie es obligatoria")
    @Column(nullable = false)
    private String especie;

    @NotNull(message = "la edad es obligatorio")
    @Column(nullable = false)
    private Integer edad;

    @ManyToOne
        @JoinColumn(name = "id_propietario")
        private Propietario propietario;

}

