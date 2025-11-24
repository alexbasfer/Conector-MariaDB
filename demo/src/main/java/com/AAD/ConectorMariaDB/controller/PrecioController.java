package com.AAD.ConectorMariaDB.controller;

import com.AAD.ConectorMariaDB.repository.PrecioRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PrecioController {
    private final PrecioRepository repo;

    public PrecioController(PrecioRepository repo) { this.repo = repo; }

    @GetMapping("/precios")
    public String list(Model model) {
        model.addAttribute("precios", repo.findAll());
        model.addAttribute("pageTitle", "Precios - FilmAffinity");
        return "precios";
    }
}
