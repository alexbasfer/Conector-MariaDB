package com.AAD.ConectorMariaDB.controller;

import com.AAD.ConectorMariaDB.repository.DirectorRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DirectorController {
    private final DirectorRepository repo;

    public DirectorController(DirectorRepository repo) { this.repo = repo; }

    @GetMapping("/directores")
    public String list(Model model) {
        model.addAttribute("directores", repo.findAll());
        model.addAttribute("pageTitle", "Directores - FilmAffinity");
        return "directores";
    }
}
