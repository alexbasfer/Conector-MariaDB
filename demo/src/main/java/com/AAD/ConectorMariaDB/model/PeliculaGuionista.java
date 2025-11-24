package com.AAD.ConectorMariaDB.model;

import jakarta.persistence.*;

@Entity
@Table(name = "pelicula_guionista")
public class PeliculaGuionista {

    @EmbeddedId
    private PeliculaGuionistaId id;

    public PeliculaGuionistaId getId() { return id; }
    public void setId(PeliculaGuionistaId id) { this.id = id; }
}

