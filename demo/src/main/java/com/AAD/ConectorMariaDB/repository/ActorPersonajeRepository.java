package com.AAD.ConectorMariaDB.repository;

import com.AAD.ConectorMariaDB.model.ActorPersonaje;
import com.AAD.ConectorMariaDB.model.ActorPersonajeId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActorPersonajeRepository extends JpaRepository<ActorPersonaje, ActorPersonajeId> { }
