package com.AAD.ConectorMariaDB.controller;

import com.AAD.ConectorMariaDB.repository.UsuarioRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UsuarioController {
    private final UsuarioRepository repo;

    public UsuarioController(UsuarioRepository repo) { this.repo = repo; }

    @GetMapping("/usuarios")
    public String list(Model model) {
        model.addAttribute("usuarios", repo.findAll());
        model.addAttribute("pageTitle", "Usuarios - FilmAffinity");
        return "usuarios";
    }
}
