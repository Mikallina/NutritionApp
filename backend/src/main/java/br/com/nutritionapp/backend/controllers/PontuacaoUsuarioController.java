package br.com.nutritionapp.backend.controllers;

import br.com.nutritionapp.backend.models.PontuacaoUsuario;
import br.com.nutritionapp.backend.services.PontuacaoService;
import br.com.nutritionapp.backend.services.dto.UsuarioRankingDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pontuacoes")
public class PontuacaoUsuarioController {

    private final PontuacaoService service;

    public PontuacaoUsuarioController(PontuacaoService service) {
        this.service = service;
    }


    @PostMapping
    public ResponseEntity<PontuacaoUsuario> adicionarPontuacao(
            @RequestParam Long usuarioId,
            @RequestParam Long desafioId,
            @RequestParam int pontos,
            @RequestParam String motivo
    ) {
        PontuacaoUsuario pontuacao = service.adicionarPontuacao(usuarioId, desafioId, pontos, motivo);
        return ResponseEntity.ok(pontuacao);
    }

    @GetMapping("/ranking/{desafioId}")
    public ResponseEntity<List<UsuarioRankingDTO>> ranking(@PathVariable Long desafioId) {
        return ResponseEntity.ok(service.obterRankingPorDesafio(desafioId));
    }
}
