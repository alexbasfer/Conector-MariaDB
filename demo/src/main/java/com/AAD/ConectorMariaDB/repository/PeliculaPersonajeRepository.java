package com.AAD.ConectorMariaDB.repository;

import com.AAD.ConectorMariaDB.model.PeliculaPersonaje;
import com.AAD.ConectorMariaDB.model.PeliculaPersonajeId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PeliculaPersonajeRepository extends JpaRepository<PeliculaPersonaje, PeliculaPersonajeId> { }
