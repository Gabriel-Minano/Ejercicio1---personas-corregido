package com.springboot.app.personas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.springboot.app.personas.model.Persona;
import com.springboot.app.personas.service.PersonaService;

@Controller
@RequestMapping("/")
public class PersonaController {
    @Autowired
    private PersonaService service;

    @GetMapping
    public String listar(Model modelo) {
        List<Persona> lista = service.listar();
        modelo.addAttribute("lista", lista);
        return "index";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model modelo) {
        modelo.addAttribute("persona", new Persona());
        return "formulario";
    }

    @PostMapping("/guardar")
    public String guardarPersona(@ModelAttribute Persona persona){
        service.crear(persona);
        return "redirect:/";
    }

    @GetMapping("/editar/{id}")
    public String editarPersona(@PathVariable Long id, Model modelo) {
        Persona persona = service.buscarPorId(id).orElse(null);
        if (persona == null) {
            return "redirect:/";
        }
        modelo.addAttribute("persona", persona);
        return "formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarPersona(@PathVariable Long id) {
        Persona persona = service.buscarPorId(id).orElse(null);
        if (persona == null) {
            return "redirect:/";
        }
        service.eliminar(id);
        return "redirect:/";
    }

}
