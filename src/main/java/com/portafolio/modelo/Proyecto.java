package com.portafolio.modelo;

import jakarta.persistence.*;
import java.io.Serializable;

//Todo lo relacionado a proyectos del programador
@Entity
@Table(name = "PROYECTOS")
public class Proyecto implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    
    @Lob
    private String descripcion;
    
    @Column(name = "tipo_proyecto")
    private String tipoProyecto;
    
    @Column(name = "tipo_participacion")
    private String tipoParticipacion;
    
    private String tecnologias;
    
    @Column(name = "url_repo")
    private String urlRepo;
    
    @Column(name = "url_demo")
    private String urlDemo;

    // Relación Muchos a Uno: Muchos proyectos -> Un Programador
    @ManyToOne
    @JoinColumn(name = "programador_id")
    private Usuario programador;

    public Proyecto() {}

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getTipoProyecto() { return tipoProyecto; }
    public void setTipoProyecto(String tipoProyecto) { this.tipoProyecto = tipoProyecto; }

    public String getTipoParticipacion() { return tipoParticipacion; }
    public void setTipoParticipacion(String tipoParticipacion) { this.tipoParticipacion = tipoParticipacion; }

    public String getTecnologias() { return tecnologias; }
    public void setTecnologias(String tecnologias) { this.tecnologias = tecnologias; }

    public String getUrlRepo() { return urlRepo; }
    public void setUrlRepo(String urlRepo) { this.urlRepo = urlRepo; }

    public String getUrlDemo() { return urlDemo; }
    public void setUrlDemo(String urlDemo) { this.urlDemo = urlDemo; }

    public Usuario getProgramador() { return programador; }
    public void setProgramador(Usuario programador) { this.programador = programador; }
}