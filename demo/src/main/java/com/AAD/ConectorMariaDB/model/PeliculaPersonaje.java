package com.AAD.ConectorMariaDB.model;

import jakarta.persistence.*;

@Entity
@Table(name = "pelicula_personaje")
public class PeliculaPersonaje {

    @EmbeddedId
    private PeliculaPersonajeId id;

    public PeliculaPersonajeId getId() { return id; }
    public void setId(PeliculaPersonajeId id) { this.id = id; }
}

