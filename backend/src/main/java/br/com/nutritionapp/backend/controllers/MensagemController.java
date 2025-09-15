package br.com.nutritionapp.backend.controllers;

import br.com.nutritionapp.backend.models.MensagemChat;
import br.com.nutritionapp.backend.services.MensagemChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chat")
public class MensagemController {

    private final MensagemChatService service;

    public MensagemController(MensagemChatService service) {
        this.service = service;
    }


    @PostMapping
    public ResponseEntity<MensagemChat> enviar(
            @RequestParam Long usuarioId,
            @RequestParam Long desafioId,
            @RequestBody String conteudo
    ) {
        return ResponseEntity.ok(service.enviarMensagem(usuarioId, desafioId, conteudo));
    }

    @GetMapping("/{desafioId}")
    public ResponseEntity<List<MensagemChat>> listarPorDesafio(@PathVariable Long desafioId) {
        return ResponseEntity.ok(service.listarMensagensPorDesafio(desafioId));
    }
}
