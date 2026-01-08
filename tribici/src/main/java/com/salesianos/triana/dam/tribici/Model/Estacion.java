package com.salesianos.triana.dam.tribici.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
public class Estacion {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    private Long numero;
    @Column(unique = true)
    private String nombre;
    @Column(unique = true)
    private double coordenadas;
    private Long capacidad;

    @ManyToOne
    private List<Bicicleta> listaBicicletas  = new ArrayList<>();

    @ManyToOne
    private List<Uso> listaUso = new ArrayList<>();
}
