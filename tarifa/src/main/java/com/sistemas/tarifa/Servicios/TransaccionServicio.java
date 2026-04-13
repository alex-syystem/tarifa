package com.sistemas.tarifa.Servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sistemas.tarifa.Entidades.EstadoTarjeta;
import com.sistemas.tarifa.Entidades.Tarjeta;
import com.sistemas.tarifa.Entidades.TipoTarjeta;
import com.sistemas.tarifa.Entidades.TipoTransaccion;
import com.sistemas.tarifa.Entidades.Transaccion;
import com.sistemas.tarifa.Repositorios.TarjetaRepositorio;
import com.sistemas.tarifa.Repositorios.TransaccionRepositorio;

import lombok.NoArgsConstructor;

@Service
@NoArgsConstructor
public class TransaccionServicio {

    @Autowired
    private TransaccionRepositorio transaccionRepositorio;

    @Autowired
    private TarjetaRepositorio tarjetaRepositorio;

    //  RECARGAR
    public String recargar(String numeroTarjeta, double monto){

        Tarjeta tarjeta = tarjetaRepositorio.findByNumeroTarjeta(numeroTarjeta)
                .orElseThrow(() -> new RuntimeException("Tarjeta no encontrada"));

        if(tarjeta.getEstado() != EstadoTarjeta.ACTIVA){
            throw new RuntimeException("Tarjeta bloqueada");
        }

        if(monto <= 0 || monto % 0.05 != 0){
            throw new RuntimeException("Monto inválido (debe ser positivo y múltiplo de 0.05)");
        }

        double saldo = tarjeta.getSaldo();

        // pagar deuda primero
        if(saldo < 0){
            double deuda = Math.abs(saldo);

            if(monto >= deuda){
                monto -= deuda;
                tarjeta.setSaldo(0);
            } else {
                tarjeta.setSaldo(saldo + monto);
                monto = 0;
            }
        }

        // sumar saldo restante
        tarjeta.setSaldo(tarjeta.getSaldo() + monto);

        // guardar transacción
        Transaccion t = new Transaccion();
        t.setTipo(TipoTransaccion.RECARGA);
        t.setMonto(monto);
        t.setTarjeta(tarjeta);

        tarjetaRepositorio.save(tarjeta);
        transaccionRepositorio.save(t);

        return "Recarga exitosa";
    }

    //  PAGAR PASAJE
    public String pagar(String numeroTarjeta){

        Tarjeta tarjeta = tarjetaRepositorio.findByNumeroTarjeta(numeroTarjeta)
                .orElseThrow(() -> new RuntimeException("Tarjeta no encontrada"));

        if(tarjeta.getEstado() != EstadoTarjeta.ACTIVA){
            throw new RuntimeException("Tarjeta bloqueada");
        }

        double precio = (tarjeta.getTipo() == TipoTarjeta.NORMAL) ? 0.30 : 0.15;
        double limite = (tarjeta.getTipo() == TipoTarjeta.NORMAL) ? -0.25 : -0.10;

        double nuevoSaldo = tarjeta.getSaldo() - precio;

        // si ya está en negativo, no puede pagar otra vez
        if(tarjeta.getSaldo() < 0){
            throw new RuntimeException("Ya utilizó el crédito");
        }

        // validar límite de deuda
        if(nuevoSaldo < limite){
            throw new RuntimeException("No tiene saldo suficiente");
        }

        tarjeta.setSaldo(nuevoSaldo);

        // guardar transacción
        Transaccion t = new Transaccion();
        t.setTipo(TipoTransaccion.PAGO);
        t.setMonto(precio);
        t.setTarjeta(tarjeta);

        tarjetaRepositorio.save(tarjeta);
        transaccionRepositorio.save(t);

        return "Pago realizado";
    }

    //  HISTORIAL
    public List<Transaccion> historial(String numeroTarjeta){
        return transaccionRepositorio.findByTarjetaNumeroTarjeta(numeroTarjeta);
    }
}
