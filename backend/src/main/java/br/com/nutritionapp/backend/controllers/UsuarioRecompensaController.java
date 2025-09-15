package br.com.nutritionapp.backend.controllers;


import br.com.nutritionapp.backend.models.UsuarioRecompensa;
import br.com.nutritionapp.backend.services.UsuarioRecompensaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuario-recompensas")
public class UsuarioRecompensaController {

    private final UsuarioRecompensaService service;

    public UsuarioRecompensaController(UsuarioRecompensaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<UsuarioRecompensa> concederRecompensa(
            @RequestParam Long usuarioId,
            @RequestParam Long recompensaId
    ) {
        return ResponseEntity.ok(service.concederRecompensa(usuarioId, recompensaId));
    }

    @GetMapping("/{usuarioId}")
    public ResponseEntity<List<UsuarioRecompensa>> listarRecompensas(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(service.listarRecompensasDoUsuario(usuarioId));
    }
}
