package com.portafolio.datos;

import com.portafolio.modelo.Proyecto;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProyectoRepositorio extends JpaRepository<Proyecto, Long> {
    List<Proyecto> findByProgramadorId(Long programadorId);
}