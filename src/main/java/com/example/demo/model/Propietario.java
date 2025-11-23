package com.example.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Propietario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Propietario
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_propietario;

    @NotBlank(message = "el nombre es obligatorio")
    @Column(nullable = false)
    private String nombre;

    @NotBlank(message = "el documento es obligatorio")
    @Column(nullable = false)
    private String documento;

    @NotBlank(message = "el telefono es obligatorio")
    @Column(nullable = false)
    private String telefono;

    @OneToMany(mappedBy = "propietario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Mascota> mascotas = new ArrayList<>();

}


