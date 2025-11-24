package com.AAD.ConectorMariaDB.model;

import jakarta.persistence.*;

@Entity
@Table(name = "pelicula_grupo")
public class PeliculaGrupo {

    @EmbeddedId
    private PeliculaGrupoId id;

    public PeliculaGrupoId getId() { return id; }
    public void setId(PeliculaGrupoId id) { this.id = id; }
}
