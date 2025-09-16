package br.com.nutritionapp.backend.controllers;


import br.com.nutritionapp.backend.models.Dieta;
import br.com.nutritionapp.backend.services.DietaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dietas")
public class DietaController {

    private final DietaService dietaService;

    public DietaController(DietaService dietaService) {
        this.dietaService = dietaService;
    }

    @GetMapping
    public List<Dieta> listarTodas() {
        return dietaService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Dieta> buscarPorId(@PathVariable Long id) {
        return dietaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
