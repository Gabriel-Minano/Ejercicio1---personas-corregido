package com.springboot.app.personas.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.springboot.app.personas.model.Persona;

@Repository
public interface PersonaRepository extends CrudRepository<Persona, Long>{

}
