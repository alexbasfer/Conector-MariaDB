package com.AAD.ConectorMariaDB.controller;

import com.AAD.ConectorMariaDB.repository.ComentarioRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ComentarioController {
    private final ComentarioRepository repo;

    public ComentarioController(ComentarioRepository repo) { this.repo = repo; }

    @GetMapping("/comentarios")
    public String list(Model model) {
        model.addAttribute("comentarios", repo.findAll());
        model.addAttribute("pageTitle", "Comentarios - FilmAffinity");
        return "comentarios";
    }
}
