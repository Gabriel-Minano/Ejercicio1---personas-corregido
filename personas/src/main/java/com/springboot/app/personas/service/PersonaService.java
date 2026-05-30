package com.springboot.app.personas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.app.personas.model.Persona;
import com.springboot.app.personas.repository.PersonaRepository;

@Service
public class PersonaService {
    @Autowired
    private PersonaRepository repository;

    public Persona crear(Persona p) {
        return repository.save(p);
    }

    public List<Persona> listar() {
        return (List<Persona>) repository.findAll();
    }

    public Optional<Persona> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
