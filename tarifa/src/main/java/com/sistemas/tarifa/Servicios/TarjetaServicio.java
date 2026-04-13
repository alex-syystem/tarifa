package com.sistemas.tarifa.Servicios;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sistemas.tarifa.Entidades.EstadoTarjeta;
import com.sistemas.tarifa.Entidades.Tarjeta;
import com.sistemas.tarifa.Repositorios.TarjetaRepositorio;

import lombok.NoArgsConstructor;

@Service
@NoArgsConstructor
public class TarjetaServicio {

    @Autowired
    private TarjetaRepositorio tarjetaRepositorio;

    public Tarjeta guardarTarjeta(Tarjeta tarjeta){

        // saldo inicial
        tarjeta.setSaldo(0.0);

        // estado inicial
        tarjeta.setEstado(EstadoTarjeta.ACTIVA);

        // bloquear tarjetas anteriores del usuario
        List<Tarjeta> tarjetas = tarjetaRepositorio.findByUsuarioId(
                tarjeta.getUsuario().getId()
        );

        for (Tarjeta t : tarjetas){
            t.setEstado(EstadoTarjeta.BLOQUEADA);
            tarjetaRepositorio.save(t);
        }

        return tarjetaRepositorio.save(tarjeta);
    }

    public Optional<Tarjeta> buscarPorNumero(String numero){
        return tarjetaRepositorio.findByNumeroTarjeta(numero);
    }

    public List<Tarjeta> allTarjetas(){
        return tarjetaRepositorio.findAll();
    }

    public void eliminarTarjeta(Long id){
        tarjetaRepositorio.deleteById(id);
    }
}
