package com.portafolio.controlador;

import com.portafolio.fachada.PortafolioFacade;
import com.portafolio.modelo.Asesoria;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/asesorias")
@CrossOrigin(origins = "http://localhost:4200")
public class AsesoriaControlador {

    @Autowired
    private PortafolioFacade fachada;

    // URL: POST http://localhost:8080/api/asesorias/solicitar
    @PostMapping("/solicitar")
    public ResponseEntity<?> solicitarAsesoria(@RequestBody Asesoria a) {
        try {
            Asesoria nueva = fachada.solicitarAsesoria(a);
            return ResponseEntity.ok(nueva);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // URL: PUT http://localhost:8080/api/asesorias/responder
    @PutMapping("/responder")
    public Asesoria responderAsesoria(@RequestBody Asesoria a) {
        return fachada.responderAsesoria(a);
    }

    // URL: GET http://localhost:8080/api/asesorias/cliente/1
    @GetMapping("/cliente/{id}")
    public List<Asesoria> verMisSolicitudes(@PathVariable Long id) {
        return fachada.verMisAsesorias(id);
    }

    // URL: GET http://localhost:8080/api/asesorias/programador/1
    @GetMapping("/programador/{id}")
    public List<Asesoria> verBandejaEntrada(@PathVariable Long id) {
        return fachada.verBandejaEntrada(id);
    }
}