package com.AAD.ConectorMariaDB.model;

import jakarta.persistence.*;

@Entity
@Table(name = "personaje_grupo")
public class PersonajeGrupo {

    @EmbeddedId
    private PersonajeGrupoId id;

    public PersonajeGrupoId getId() { return id; }
    public void setId(PersonajeGrupoId id) { this.id = id; }
}
