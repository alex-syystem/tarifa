package com.sistemas.tarifa.Controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sistemas.tarifa.Entidades.Tarjeta;
import com.sistemas.tarifa.Servicios.TarjetaServicio;

@RestController
@RequestMapping("/api/tarjetas")
public class TarjetaControlador {
    
    @Autowired
    private TarjetaServicio tarjetaServicio;

    @PostMapping
    public Tarjeta crearTarjeta(@RequestBody Tarjeta tarjeta){
        return tarjetaServicio.guardarTarjeta(tarjeta);
    }

    @GetMapping
    public List<Tarjeta> obtenerTarjetas(){
        return tarjetaServicio.allTarjetas();
    }

    @GetMapping("/{numero}")
    public Tarjeta obtenerTarjetaPorNumero(@PathVariable String numero){
        return tarjetaServicio.buscarPorNumero(numero)
                .orElseThrow(() -> new RuntimeException("Tarjeta no encontrada"));
    }

    @DeleteMapping("/{id}")
    public void eliminarTarjeta(@PathVariable Long id){
        tarjetaServicio.eliminarTarjeta(id);
    }
}
