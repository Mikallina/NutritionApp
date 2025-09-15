package br.com.nutritionapp.backend.controllers;

import br.com.nutritionapp.backend.models.Recompensa;
import br.com.nutritionapp.backend.services.RecompensaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recompensas")
public class RecompensaController {

    private final RecompensaService service;

    public RecompensaController(RecompensaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Recompensa> criar(@RequestBody Recompensa recompensa) {
        return ResponseEntity.ok(service.salvar(recompensa));
    }

    @GetMapping
    public List<Recompensa> listarTodas() {
        return service.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Recompensa> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }
}