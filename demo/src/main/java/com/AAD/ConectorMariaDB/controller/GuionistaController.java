package com.AAD.ConectorMariaDB.controller;

import com.AAD.ConectorMariaDB.repository.GuionistaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GuionistaController {
    private final GuionistaRepository repo;

    public GuionistaController(GuionistaRepository repo) { this.repo = repo; }

    @GetMapping("/guionistas")
    public String list(Model model) {
        model.addAttribute("guionistas", repo.findAll());
        model.addAttribute("pageTitle", "Guionistas - FilmAffinity");
        return "guionistas";
    }
}
