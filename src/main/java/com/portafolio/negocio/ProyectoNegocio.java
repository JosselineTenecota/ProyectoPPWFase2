package com.portafolio.negocio;

import com.portafolio.datos.ProyectoRepositorio;
import com.portafolio.modelo.Proyecto;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProyectoNegocio {
    @Autowired
    private ProyectoRepositorio proyectoRepo;

    public Proyecto guardarProyecto(Proyecto p) {
        return proyectoRepo.save(p);
    }

    public List<Proyecto> listarPorProgramador(Long id) {
        return proyectoRepo.findByProgramadorId(id);
    }
}