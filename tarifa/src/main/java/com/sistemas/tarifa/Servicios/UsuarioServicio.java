package com.sistemas.tarifa.Servicios;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sistemas.tarifa.Entidades.Usuario;
import com.sistemas.tarifa.Repositorios.UsuarioRepositorio;

import lombok.NoArgsConstructor;

@Service
@NoArgsConstructor

public class UsuarioServicio {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    public Usuario guardarUsuario(Usuario usuario){
        return usuarioRepositorio.save(usuario);
    }

    public void eliminarUsuario(Long id){
        usuarioRepositorio.deleteById(id);
    }

    public List<Usuario> allUsuarios(){
        return usuarioRepositorio.findAll();
    }

    public Optional<Usuario> buscarUsuarioPorId(Long id){
        return usuarioRepositorio.findById(id);
    }

    public Optional<Usuario> buscarUsuarioPorCedula(String cedula){
        return usuarioRepositorio.findByCedula(cedula);
    }

    public Optional<Usuario> buscarUsuarioPorEmail(String email){
        return usuarioRepositorio.findByEmail(email);
    }

    
    
}
