package com.salesianos.triana.dam.tribici.Model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
public class Uso {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private double coste;

    @ManyToOne
    private List<Usuario> listaUsuarios = new ArrayList<>();

    @ManyToOne
    private Estacion estacion;

    @ManyToOne
    private List<Bicicleta> listaBicicletas = new ArrayList<>();
}
