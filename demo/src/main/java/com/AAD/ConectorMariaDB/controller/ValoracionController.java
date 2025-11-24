package com.AAD.ConectorMariaDB.controller;

import com.AAD.ConectorMariaDB.repository.ValoracionRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ValoracionController {
    private final ValoracionRepository repo;

    public ValoracionController(ValoracionRepository repo) { this.repo = repo; }

    @GetMapping("/valoraciones")
    public String list(Model model) {
        model.addAttribute("valoraciones", repo.findAll());
        model.addAttribute("pageTitle", "Valoraciones - FilmAffinity");
        return "valoraciones";
    }
}
