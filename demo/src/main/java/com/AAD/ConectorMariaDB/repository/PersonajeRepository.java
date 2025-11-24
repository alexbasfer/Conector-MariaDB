package com.AAD.ConectorMariaDB.repository;

import com.AAD.ConectorMariaDB.model.Personaje;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonajeRepository extends JpaRepository<Personaje, Integer> { }
