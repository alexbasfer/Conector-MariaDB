package com.AAD.ConectorMariaDB.repository;

import com.AAD.ConectorMariaDB.model.PeliculaDirector;
import com.AAD.ConectorMariaDB.model.PeliculaDirectorId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PeliculaDirectorRepository extends JpaRepository<PeliculaDirector, PeliculaDirectorId> { }
