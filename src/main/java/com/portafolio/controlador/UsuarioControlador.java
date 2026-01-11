package com.portafolio.controlador;

import com.portafolio.fachada.PortafolioFacade;
import com.portafolio.modelo.Usuario;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios") // <--- ESTA ES LA URL QUE NO ENCONTRABA
@CrossOrigin(origins = "*") // Permite acceso desde cualquier lado (Angular)
public class UsuarioControlador {

    @Autowired
    private PortafolioFacade fachada;

    // URL: GET http://localhost:8080/api/usuarios
    @GetMapping
    public List<Usuario> listarUsuarios() {
        return fachada.obtenerUsuarios();
    }
}