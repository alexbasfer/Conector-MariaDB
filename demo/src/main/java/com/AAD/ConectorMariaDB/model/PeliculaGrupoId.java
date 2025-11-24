package com.AAD.ConectorMariaDB.model;

import jakarta.persistence.Embeddable;
import java.io.Serializable;

@Embeddable
public class PeliculaGrupoId implements Serializable {

    private Integer idPelicula;
    private Integer idGrupo;

    public Integer getIdPelicula() { return idPelicula; }
    public void setIdPelicula(Integer idPelicula) { this.idPelicula = idPelicula; }

    public Integer getIdGrupo() { return idGrupo; }
    public void setIdGrupo(Integer idGrupo) { this.idGrupo = idGrupo; }
}
