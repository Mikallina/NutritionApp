package br.com.nutritionapp.backend.controllers;

import br.com.nutritionapp.backend.models.DadosSmartband;
import br.com.nutritionapp.backend.services.DadosSmartbandService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/smartband")
public class DadosSmartbandController {

    private final DadosSmartbandService service;

    public DadosSmartbandController(DadosSmartbandService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<DadosSmartband> registrar(@RequestBody DadosSmartband dados) {
        return ResponseEntity.ok(service.salvar(dados));
    }

    @GetMapping
    public ResponseEntity<List<DadosSmartband>> buscarPorPeriodo(
            @RequestParam Long usuarioId,
            @RequestParam String inicio,
            @RequestParam String fim
    ) {
        LocalDate dataInicio = LocalDate.parse(inicio);
        LocalDate dataFim = LocalDate.parse(fim);
        return ResponseEntity.ok(service.buscarPorUsuarioEPeriodo(usuarioId, dataInicio, dataFim));
    }
}