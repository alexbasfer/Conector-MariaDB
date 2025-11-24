package com.AAD.ConectorMariaDB.repository;

import com.AAD.ConectorMariaDB.model.PeliculaGrupo;
import com.AAD.ConectorMariaDB.model.PeliculaGrupoId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PeliculaGrupoRepository extends JpaRepository<PeliculaGrupo, PeliculaGrupoId> { }
