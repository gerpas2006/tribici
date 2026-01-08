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
public class Usuario {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    private String nombre;
    @Column(unique = true)
    private Long numTarjeta;
    private Long pin;
    private double saldo;

    @OneToMany
    private Uso uso;
}
