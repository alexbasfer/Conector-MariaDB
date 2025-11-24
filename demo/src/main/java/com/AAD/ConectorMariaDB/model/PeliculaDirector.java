package com.AAD.ConectorMariaDB.model;

import jakarta.persistence.*;

@Entity
@Table(name = "pelicula_director")
public class PeliculaDirector {

    @EmbeddedId
    private PeliculaDirectorId id;

    public PeliculaDirectorId getId() { return id; }
    public void setId(PeliculaDirectorId id) { this.id = id; }
}

