package br.com.nutritionapp.backend.controllers;

import br.com.nutritionapp.backend.models.Desafio;
import br.com.nutritionapp.backend.services.DesafioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/desafios")
public class DesafioViewController {

    private final DesafioService desafioService;

    public DesafioViewController(DesafioService desafioService) {
        this.desafioService = desafioService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("desafios", desafioService.listarTodos());
        return "desafios/listar";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("desafio", new Desafio());
        return "desafios/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Desafio desafio) {
        desafioService.salvar(desafio);
        return "redirect:/desafios";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Desafio desafio = desafioService.buscarPorId(id).orElseThrow();
        model.addAttribute("desafio", desafio);
        return "desafios/form";
    }

    @GetMapping("/deletar/{id}")
    public String deletar(@PathVariable Long id) {
        desafioService.deletar(id);
        return "redirect:/desafios";
    }
}
