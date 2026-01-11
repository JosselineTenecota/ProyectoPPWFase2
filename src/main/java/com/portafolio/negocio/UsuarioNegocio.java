package com.portafolio.negocio;

import com.portafolio.datos.UsuarioRepositorio;
import com.portafolio.modelo.Usuario;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioNegocio {

    @Autowired
    private UsuarioRepositorio usuarioRepo;

    public List<Usuario> listarTodos() {
        return usuarioRepo.findAll();
    }
    
    // Agregamos login básico para que compile la fachada luego
    public Usuario validarCredenciales(String correo, String password) {
        return null; // Lógica pendiente
    }
    public Usuario guardarUsuario(Usuario u) {
        return usuarioRepo.save(u);
    }
}