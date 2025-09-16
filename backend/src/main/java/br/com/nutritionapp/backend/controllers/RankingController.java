package br.com.nutritionapp.backend.controllers;

import br.com.nutritionapp.backend.models.Ranking;
import br.com.nutritionapp.backend.services.RankingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ranking")
public class RankingController {

    private final RankingService rankingService;

    public RankingController(RankingService rankingService) {
        this.rankingService = rankingService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("ranking", rankingService.listar());
        return "ranking/listar";
    }

    @GetMapping("/form")
    public String form(@RequestParam(value = "id", required = false) Long id, Model model) {
        Ranking ranking = (id == null) ? new Ranking() : rankingService.buscarPorId(id);
        model.addAttribute("ranking", ranking);
        return "ranking/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Ranking ranking) {
        rankingService.salvar(ranking);
        return "redirect:/ranking";
    }
}