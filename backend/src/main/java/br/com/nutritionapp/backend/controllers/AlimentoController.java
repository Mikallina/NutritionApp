package br.com.nutritionapp.backend.controllers;


import br.com.nutritionapp.backend.models.Alimento;
import br.com.nutritionapp.backend.models.enums.CategoriaAlimento;
import br.com.nutritionapp.backend.repositories.AlimentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/alimentos")
public class AlimentoController {

    private final AlimentoRepository alimentoRepository;

    public AlimentoController(AlimentoRepository alimentoRepository) {
        this.alimentoRepository = alimentoRepository;
    }

    @GetMapping("/ate-calorias/{calorias}")
    public List<Alimento> buscarPorCalorias(@PathVariable Double calorias) {
        return alimentoRepository.findByCaloriasLessThanEqual(calorias);
    }

    @GetMapping ("/categoria/{categoria}")
    public List<Alimento> buscarPorCategoria(@PathVariable CategoriaAlimento categoria){
        return alimentoRepository.findByCategoria(categoria);
    }

}
