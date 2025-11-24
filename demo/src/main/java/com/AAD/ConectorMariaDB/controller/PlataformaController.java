package com.AAD.ConectorMariaDB.controller;

import com.AAD.ConectorMariaDB.repository.PlataformaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PlataformaController {
    private final PlataformaRepository repo;

    public PlataformaController(PlataformaRepository repo) { this.repo = repo; }

    @GetMapping("/plataformas")
    public String list(Model model) {
        model.addAttribute("plataformas", repo.findAll());
        model.addAttribute("pageTitle", "Plataformas - FilmAffinity");
        return "plataformas";
    }
}
