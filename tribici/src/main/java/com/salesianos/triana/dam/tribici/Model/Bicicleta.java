package com.salesianos.triana.dam.tribici.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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

    @ManyToOne
    private Estacion estacion;

    @ManyToOne
    private Uso uso;


}
