package com.sistemas.tarifa.Controladores;

import java.util.Map;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sistemas.tarifa.DTO.LoginRequest;
import com.sistemas.tarifa.Entidades.Usuario;
import com.sistemas.tarifa.Seguridad.JwtUtil;
import com.sistemas.tarifa.Servicios.UsuarioServicio;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/login")
@RequiredArgsConstructor
public class LoginControlador {

    private final UsuarioServicio usuarioServicio;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    @PostMapping
    public Map<String, String> login(@RequestBody LoginRequest request){

        Usuario usuario = usuarioServicio.buscarUsuarioPorEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if(!passwordEncoder.matches(request.getPassword(), usuario.getPassword())){
            throw new RuntimeException("Credenciales inválidas");
        }

        String token = jwtUtil.generarToken(request.getEmail());

        return Map.of("token", token);
    }
    
}
