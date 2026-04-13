package com.sistemas.tarifa.Controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sistemas.tarifa.Entidades.Transaccion;
import com.sistemas.tarifa.Servicios.TransaccionServicio;

@RestController
@RequestMapping("/api/transacciones")
public class TransaccionControlador {
    
    @Autowired
    private TransaccionServicio transaccionServicio;

    //  RECARGAR
    @PostMapping("/recargar")
    public String recargar(@RequestParam String numeroTarjeta,
        @RequestParam double monto){
        return transaccionServicio.recargar(numeroTarjeta, monto);
    }

    //  PAGAR
    @PostMapping("/pagar")
    public String pagar(@RequestParam String numeroTarjeta){
        return transaccionServicio.pagar(numeroTarjeta);
    }

    //  HISTORIAL
    @GetMapping("/{numeroTarjeta}")
    public List<Transaccion> historial(@PathVariable String numeroTarjeta){
        return transaccionServicio.historial(numeroTarjeta);
    }


}
