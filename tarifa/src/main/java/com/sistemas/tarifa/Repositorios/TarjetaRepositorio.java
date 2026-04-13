package com.sistemas.tarifa.Repositorios;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sistemas.tarifa.Entidades.Tarjeta;

public interface TarjetaRepositorio extends JpaRepository<Tarjeta, Long> {

    Optional<Tarjeta> findByNumeroTarjeta(String numeroTarjeta);

    List<Tarjeta> findByUsuarioId(Long usuarioId);
}