package com.portafolio.datos;

import com.portafolio.modelo.Asesoria;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AsesoriaRepositorio extends JpaRepository<Asesoria, Long> {
    List<Asesoria> findByClienteId(Long clienteId);
    List<Asesoria> findByProgramadorId(Long programadorId);
}