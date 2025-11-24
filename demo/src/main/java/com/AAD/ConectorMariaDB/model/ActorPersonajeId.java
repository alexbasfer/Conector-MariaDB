package com.AAD.ConectorMariaDB.model;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
@Embeddable
public class ActorPersonajeId implements Serializable {
    private Integer idActor;
    private Integer idPersonaje;
    // getters y setters
    public Integer getIdActor() { return idActor; }
    public void setIdActor(Integer idActor) { this.idActor = idActor; }
    public Integer getIdPersonaje() { return idPersonaje; }
    public void setIdPersonaje(Integer idPersonaje) { this.idPersonaje =
            idPersonaje; }
}
