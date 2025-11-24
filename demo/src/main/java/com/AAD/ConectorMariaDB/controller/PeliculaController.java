package com.AAD.ConectorMariaDB.controller;

import com.AAD.ConectorMariaDB.repository.PeliculaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PeliculaController {
    private final PeliculaRepository repo;

    public PeliculaController(PeliculaRepository repo) { this.repo = repo; }

    @GetMapping("/peliculas")
    public String list(Model model) {
        model.addAttribute("peliculas", repo.findAll());
        model.addAttribute("pageTitle", "Peliculas - FilmAffinity");
        return "peliculas";
    }
}
