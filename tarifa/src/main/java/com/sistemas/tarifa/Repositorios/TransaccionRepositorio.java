package com.sistemas.tarifa.Repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sistemas.tarifa.Entidades.Transaccion;

public interface TransaccionRepositorio extends JpaRepository<Transaccion, Long> {
    
    List<Transaccion> findByTarjetaNumeroTarjeta(String numeroTarjeta);
}
