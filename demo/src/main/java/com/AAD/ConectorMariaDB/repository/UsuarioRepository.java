package com.AAD.ConectorMariaDB.repository;

import com.AAD.ConectorMariaDB.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, String> { }
