package com.AAD.ConectorMariaDB.model;

import jakarta.persistence.Embeddable;
import java.io.Serializable;

@Embeddable
public class PeliculaGuionistaId implements Serializable {

    private Integer idPelicula;
    private Integer idGuionista;

    public Integer getIdPelicula() { return idPelicula; }
    public void setIdPelicula(Integer idPelicula) { this.idPelicula = idPelicula; }

    public Integer getIdGuionista() { return idGuionista; }
    public void setIdGuionista(Integer idGuionista) { this.idGuionista = idGuionista; }
}
