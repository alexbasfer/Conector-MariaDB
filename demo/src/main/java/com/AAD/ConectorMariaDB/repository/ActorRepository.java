package com.AAD.ConectorMariaDB.repository;

import com.AAD.ConectorMariaDB.model.Actor;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ActorRepository extends JpaRepository<Actor, Integer> { }