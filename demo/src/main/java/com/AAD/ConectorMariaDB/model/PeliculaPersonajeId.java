package com.AAD.ConectorMariaDB.model;

import jakarta.persistence.Embeddable;
import java.io.Serializable;

@Embeddable
public class PeliculaPersonajeId implements Serializable {

    private Integer idPelicula;
    private Integer idPersonaje;

    public Integer getIdPelicula() { return idPelicula; }
    public void setIdPelicula(Integer idPelicula) { this.idPelicula = idPelicula; }

    public Integer getIdPersonaje() { return idPersonaje; }
    public void setIdPersonaje(Integer idPersonaje) { this.idPersonaje = idPersonaje; }
}

