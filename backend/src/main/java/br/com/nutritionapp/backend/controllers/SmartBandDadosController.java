package br.com.nutritionapp.backend.controllers;

import br.com.nutritionapp.backend.models.DadosSmartband;
import br.com.nutritionapp.backend.services.DadosSmartbandService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public class SmartBandDadosController {

    private final DadosSmartbandService dadosSmartbandService;

    public SmartBandDadosController(DadosSmartbandService dadosSmartbandService) {
        this.dadosSmartbandService = dadosSmartbandService;
    }

    @PostMapping("/api/smartband/dados")
    public ResponseEntity<?> receberDadosSmartband(@RequestBody DadosSmartband dados) {
        dadosSmartbandService.salvar(dados);
        return ResponseEntity.ok().build();
    }
}
