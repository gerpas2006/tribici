package com.salesianos.triana.dam.tribici.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
public class Bicicleta {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    @Column(unique = true)
    private String marca;
    @Column(unique = true)
    private String modelo;
    @Enumerated
    private Estado estado;

    @OneToMany
    private Estacion estacion;

    @ManyToOne
    private List<Uso> ListaUso = new ArrayList<>();


}
