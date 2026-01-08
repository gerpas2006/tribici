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
public class Usuario {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    private String nombre;
    @Column(unique = true)
    private Long numTarjeta;
    private Long pin;
    private double saldo;

    @ManyToOne
    private List<Uso> listaUso = new ArrayList<>();
}
