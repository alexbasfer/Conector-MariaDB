package com.AAD.ConectorMariaDB.repository;

import com.AAD.ConectorMariaDB.model.Disponibilidad;
import com.AAD.ConectorMariaDB.model.DisponibilidadId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DisponibilidadRepository extends JpaRepository<Disponibilidad, DisponibilidadId> { }
