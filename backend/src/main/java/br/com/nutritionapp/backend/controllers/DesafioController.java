package br.com.nutritionapp.backend.controllers;


import br.com.nutritionapp.backend.models.Desafio;
import br.com.nutritionapp.backend.models.Dieta;
import br.com.nutritionapp.backend.models.Usuario;
import br.com.nutritionapp.backend.repositories.DesafioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/desafios")
public class DesafioController {
    @Autowired
    private DesafioRepository desafioRepository;

    @GetMapping
    public List<Desafio> getAll(){
        return desafioRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<Desafio> inserirDesafio(@RequestBody Desafio desafio){
        return ResponseEntity.ok(desafioRepository.save(desafio));
    }



}
