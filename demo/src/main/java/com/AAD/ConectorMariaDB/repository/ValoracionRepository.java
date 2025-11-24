package com.AAD.ConectorMariaDB.repository;

import com.AAD.ConectorMariaDB.model.Valoracion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ValoracionRepository extends JpaRepository<Valoracion, Integer> { }
