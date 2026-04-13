package com.sistemas.tarifa.Seguridad;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.sistemas.tarifa.Entidades.Rol;
import com.sistemas.tarifa.Entidades.Usuario;
import com.sistemas.tarifa.Servicios.UsuarioServicio;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initUsuarios(UsuarioServicio usuarioServicio,
                                          PasswordEncoder passwordEncoder) {
        return args -> {

            String email = "admin@transporte.com";

            if (usuarioServicio.buscarUsuarioPorEmail(email).isEmpty()) {

                Usuario admin = new Usuario();
                admin.setCedula("0320302030");
                admin.setNombre("Administrador");
                admin.setApellido("General");
                admin.setTelefono("0992121101");
                admin.setDireccion("Sistema");
                admin.setEmail(email);
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRol(Rol.ADMIN);

                usuarioServicio.guardarUsuario(admin);

                System.out.println("✅ Admin creado");
            }
        };
    }
    
}
