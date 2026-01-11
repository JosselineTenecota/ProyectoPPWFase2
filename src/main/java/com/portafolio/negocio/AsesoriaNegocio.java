package com.portafolio.negocio;

import com.portafolio.datos.AsesoriaRepositorio;
import com.portafolio.modelo.Asesoria;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AsesoriaNegocio {
    @Autowired
    private AsesoriaRepositorio asesoriaRepo;

    public Asesoria solicitarAsesoria(Asesoria a) {
        a.setEstado("PENDIENTE");
        return asesoriaRepo.save(a);
    }

    public Asesoria responderAsesoria(Asesoria a) {
        return asesoriaRepo.save(a);
    }

    public List<Asesoria> listarPorCliente(Long id) {
        return asesoriaRepo.findByClienteId(id);
    }

    public List<Asesoria> listarPorProgramador(Long id) {
        return asesoriaRepo.findByProgramadorId(id);
    }
}