package com.portafolio.fachada;

import com.portafolio.modelo.Asesoria;
import com.portafolio.modelo.Proyecto;
import com.portafolio.modelo.Usuario;
import com.portafolio.negocio.AsesoriaNegocio;
import com.portafolio.negocio.ProyectoNegocio;
import com.portafolio.negocio.UsuarioNegocio;
import com.portafolio.servicios.NotificacionService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PortafolioFacade {

    @Autowired
    private UsuarioNegocio usuarioNegocio;
    @Autowired
    private ProyectoNegocio proyectoNegocio;
    @Autowired
    private AsesoriaNegocio asesoriaNegocio;
    @Autowired
    private NotificacionService notificacionService;

    // --- USUARIOS ---
    public Usuario login(String correo, String pass) {
        return usuarioNegocio.validarCredenciales(correo, pass);
    }

    public Usuario registrarUsuario(Usuario u) {
        Usuario nuevo = usuarioNegocio.guardarUsuario(u);
        notificacionService.enviarCorreo(nuevo.getCorreo(), "Bienvenido", "Cuenta creada.");
        return nuevo;
    }

    public List<Usuario> obtenerUsuarios() {
        return usuarioNegocio.listarTodos();
    }

    // --- PROYECTOS (Esto arregla ProyectoControlador) ---
    public Proyecto publicarProyecto(Proyecto p) {
        return proyectoNegocio.guardarProyecto(p);
    }

    public List<Proyecto> verPortafolio(Long idProgramador) {
        return proyectoNegocio.listarPorProgramador(idProgramador);
    }

    // --- ASESORIAS (Esto arregla AsesoriaControlador) ---
    public Asesoria solicitarAsesoria(Asesoria a) {
        Asesoria nueva = asesoriaNegocio.solicitarAsesoria(a);
        notificacionService.enviarCorreo("admin@test.com", "Nueva Cita", "Alguien solicitó una cita.");
        return nueva;
    }

    public Asesoria responderAsesoria(Asesoria a) {
        Asesoria actualizada = asesoriaNegocio.responderAsesoria(a);
        if(a.getCliente() != null) {
             notificacionService.enviarCorreo(a.getCliente().getCorreo(), "Cita Actualizada", "Tu cita está " + a.getEstado());
        }
        return actualizada;
    }

    public List<Asesoria> verMisAsesorias(Long idCliente) {
        return asesoriaNegocio.listarPorCliente(idCliente);
    }

    public List<Asesoria> verBandejaEntrada(Long idProgramador) {
        return asesoriaNegocio.listarPorProgramador(idProgramador);
    }
}