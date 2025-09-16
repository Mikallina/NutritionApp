package br.com.nutritionapp.backend.controllers;

import br.com.nutritionapp.backend.models.Dieta;
import br.com.nutritionapp.backend.services.DietaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/dietas")
public class DietaViewController {

    private final DietaService dietaService;

    public DietaViewController(DietaService dietaService) {
        this.dietaService = dietaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("dietas", dietaService.listarTodas());
        return "dietas/listar";
    }

    @GetMapping("/nova")
    public String nova(Model model) {
        model.addAttribute("dieta", new Dieta());
        return "dietas/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Dieta dieta) {
        dietaService.salvar(dieta);
        return "redirect:/dietas";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Dieta dieta = dietaService.buscarPorId(id).orElseThrow(() -> new RuntimeException("Dieta não encontrada"));
        model.addAttribute("dieta", dieta);
        return "dietas/form";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        dietaService.deletar(id);
        return "redirect:/dietas";
    }
}