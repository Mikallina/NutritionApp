package br.com.nutritionapp.backend.controllers;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class HomeViewController {

    @GetMapping({"/", "/home"})
    public String home(Model model) {
        model.addAttribute("message", "Bem-vindo à página inicial do NutritionApp!");
        return "home";  // Nome do template Thymeleaf
    }



}

