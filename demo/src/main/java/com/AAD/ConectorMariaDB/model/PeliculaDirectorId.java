package com.AAD.ConectorMariaDB.model;

import jakarta.persistence.Embeddable;
import java.io.Serializable;

@Embeddable
public class PeliculaDirectorId implements Serializable {

    private Integer idPelicula;
    private Integer idDirector;

    public Integer getIdPelicula() { return idPelicula; }
    public void setIdPelicula(Integer idPelicula) { this.idPelicula = idPelicula; }

    public Integer getIdDirector() { return idDirector; }
    public void setIdDirector(Integer idDirector) { this.idDirector = idDirector; }
}

