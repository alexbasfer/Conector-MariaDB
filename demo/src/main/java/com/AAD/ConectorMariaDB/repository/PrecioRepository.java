package com.AAD.ConectorMariaDB.repository;

import com.AAD.ConectorMariaDB.model.Precio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrecioRepository extends JpaRepository<Precio, Float> { }
