package com.portafolio.modelo;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("Cliente")
public class Cliente extends Usuario {
    
    public Cliente() {
        super();
    }
}