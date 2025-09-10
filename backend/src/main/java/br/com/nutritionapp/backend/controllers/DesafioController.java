package br.com.nutritionapp.backend.controllers;


import br.com.nutritionapp.backend.models.Desafio;
import br.com.nutritionapp.backend.repositories.DesafioRepository;
import org.springframework.beans.factory.annotation.Autowired;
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
    public Desafio inserirDesafio(@RequestBody Desafio desafio){
        return desafioRepository.save(desafio);
    }



}
