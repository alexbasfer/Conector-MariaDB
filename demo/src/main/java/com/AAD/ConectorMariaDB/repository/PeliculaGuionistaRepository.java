package com.AAD.ConectorMariaDB.repository;

import com.AAD.ConectorMariaDB.model.PeliculaGuionista;
import com.AAD.ConectorMariaDB.model.PeliculaGuionistaId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PeliculaGuionistaRepository extends JpaRepository<PeliculaGuionista, PeliculaGuionistaId> { }
