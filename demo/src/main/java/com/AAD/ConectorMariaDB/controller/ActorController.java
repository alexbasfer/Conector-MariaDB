package com.AAD.ConectorMariaDB.controller;

import com.AAD.ConectorMariaDB.repository.ActorRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class ActorController {
    private final ActorRepository repo;
    public ActorController(ActorRepository repo) { this.repo = repo; }
    @GetMapping("/actores")
    public String list(Model model) {
        model.addAttribute("actores", repo.findAll());
        return "actores";
    }
}
