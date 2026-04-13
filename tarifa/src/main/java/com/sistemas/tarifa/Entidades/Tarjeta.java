package com.sistemas.tarifa.Entidades;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Tarjeta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false)
    private String numeroTarjeta;

    private double saldo;

    @Enumerated(EnumType.STRING)
    private TipoTarjeta tipo;

    @Enumerated(EnumType.STRING)
    private EstadoTarjeta estado;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;
}
