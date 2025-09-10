package br.com.nutritionapp.backend.controllers;

import br.com.nutritionapp.backend.models.Desafio;
import br.com.nutritionapp.backend.models.MensagemDesafio;
import br.com.nutritionapp.backend.repositories.DesafioRepository;
import br.com.nutritionapp.backend.repositories.MensagemDesafioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mensagens-desafio")
public class MensagemDesafioController {

    @Autowired
    private MensagemDesafioRepository mensagemRepository;

    @Autowired
    private DesafioRepository desafioRepository;

    @PostMapping
    public ResponseEntity<MensagemDesafio> criar(@RequestBody MensagemDesafio mensagem) {
        // Verifica se o desafio existe
        Long idDesafio = mensagem.getDesafio().getIdDesafio();
        Desafio desafio = desafioRepository.findById(idDesafio).orElse(null);
        if (desafio == null) return ResponseEntity.badRequest().build();

        mensagem.setDesafio(desafio);
        return ResponseEntity.ok(mensagemRepository.save(mensagem));
    }

    @GetMapping("/desafio/{idDesafio}")
    public ResponseEntity<List<MensagemDesafio>> listarPorDesafio(@PathVariable Long idDesafio) {
        Desafio desafio = desafioRepository.findById(idDesafio).orElse(null);
        if (desafio == null) return ResponseEntity.notFound().build();

        return ResponseEntity.ok(mensagemRepository.findByDesafio(desafio));
    }

    @GetMapping("/enviadas")
    public List<MensagemDesafio> listarEnviadas() {
        return mensagemRepository.findAll().stream()
                .filter(MensagemDesafio::isEnviada)
                .toList();
    }

    @GetMapping("/pendentes")
    public List<MensagemDesafio> listarPendentes() {
        return mensagemRepository.findAll().stream()
                .filter(m -> !m.isEnviada())
                .toList();
    }



}
