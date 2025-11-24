package com.AAD.ConectorMariaDB.repository;

import com.AAD.ConectorMariaDB.model.PersonajeGrupo;
import com.AAD.ConectorMariaDB.model.PersonajeGrupoId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonajeGrupoRepository extends JpaRepository<PersonajeGrupo, PersonajeGrupoId> { }
