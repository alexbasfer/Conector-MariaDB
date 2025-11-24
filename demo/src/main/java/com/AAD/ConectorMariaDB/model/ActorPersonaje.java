package com.AAD.ConectorMariaDB.model;

import jakarta.persistence.*;
@Entity
@Table(name = "actor_personaje")
public class ActorPersonaje {
    @EmbeddedId
    private ActorPersonajeId id;
    public ActorPersonajeId getId() { return id; }
    public void setId(ActorPersonajeId id) { this.id = id; }
}