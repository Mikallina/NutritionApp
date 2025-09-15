package br.com.nutritionapp.backend.controllers;


import br.com.nutritionapp.backend.models.Desafio;
import br.com.nutritionapp.backend.services.DesafioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/desafios")
public class DesafioController {


    private final DesafioService desafioService;

    public DesafioController(DesafioService desafioService) {
        this.desafioService = desafioService;
    }

    @GetMapping
    public List<Desafio> getAll(){
        return desafioService.listarTodos();
    }

    @PostMapping
    public ResponseEntity<Desafio> inserirDesafio(@RequestBody Desafio desafio){
        return ResponseEntity.ok(desafioService.salvar(desafio));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Desafio> buscarPorId(@PathVariable Long id) {
        return desafioService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Desafio> criar(@RequestBody Desafio desafio) {
        return ResponseEntity.ok(desafioService.salvar(desafio));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Desafio> atualizar(@PathVariable Long id, @RequestBody Desafio desafio) {
        return ResponseEntity.ok(desafioService.atualizar(id, desafio));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        desafioService.deletar(id);
        return ResponseEntity.noContent().build();
    }




}
