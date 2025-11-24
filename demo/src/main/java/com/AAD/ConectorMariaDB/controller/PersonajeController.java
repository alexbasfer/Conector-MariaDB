package com.AAD.ConectorMariaDB.controller;

import com.AAD.ConectorMariaDB.repository.PersonajeRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PersonajeController {
    private final PersonajeRepository repo;

    public PersonajeController(PersonajeRepository repo) { this.repo = repo; }

    @GetMapping("/personajes")
    public String list(Model model) {
        model.addAttribute("personajes", repo.findAll());
        model.addAttribute("pageTitle", "Personajes - FilmAffinity");
        return "personajes";
    }
}
