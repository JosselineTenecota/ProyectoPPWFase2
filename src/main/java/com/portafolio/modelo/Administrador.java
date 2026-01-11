
package com.portafolio.modelo;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("Administrador")
public class Administrador extends Usuario {
    
    public Administrador() {
        super();
    }
}
