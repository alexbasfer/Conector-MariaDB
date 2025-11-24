package com.AAD.ConectorMariaDB.controller;

import com.AAD.ConectorMariaDB.repository.GrupoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GrupoController {
    private final GrupoRepository repo;

    public GrupoController(GrupoRepository repo) { this.repo = repo; }

    @GetMapping("/grupos")
    public String list(Model model) {
        model.addAttribute("grupos", repo.findAll());
        model.addAttribute("pageTitle", "Grupos - FilmAffinity");
        return "grupos";
    }
}
