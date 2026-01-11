package com.portafolio.controlador;

import com.portafolio.fachada.PortafolioFacade;
import com.portafolio.modelo.Proyecto;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/proyectos")
@CrossOrigin(origins = "http://localhost:4200")
public class ProyectoControlador {

    @Autowired
    private PortafolioFacade fachada;

    // URL: POST http://localhost:8080/api/proyectos
    @PostMapping
    public Proyecto crearProyecto(@RequestBody Proyecto p) {
        return fachada.publicarProyecto(p);
    }

    // URL: GET http://localhost:8080/api/proyectos/programador/1
    @GetMapping("/programador/{id}")
    public List<Proyecto> listarPorProgramador(@PathVariable Long id) {
        return fachada.verPortafolio(id);
    }
}