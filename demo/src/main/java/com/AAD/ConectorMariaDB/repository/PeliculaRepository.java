package com.AAD.ConectorMariaDB.repository;

import com.AAD.ConectorMariaDB.model.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PeliculaRepository extends JpaRepository<Pelicula, Integer> { }
