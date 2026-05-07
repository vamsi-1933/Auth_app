package com.example.authapp.controller;

import com.example.authapp.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    private final UserRepository repo;

    public AdminController(UserRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/admin")
    public String admin(Model model) {
        model.addAttribute("users", repo.findAll());
        return "admin";
    }
}
