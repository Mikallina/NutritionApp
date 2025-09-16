package br.com.nutritionapp.backend.services;


import br.com.nutritionapp.backend.models.Dieta;
import br.com.nutritionapp.backend.repositories.DietaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DietaService {

    private final DietaRepository dietaRepository;
    public DietaService(DietaRepository dietaRepository) {
        this.dietaRepository = dietaRepository;
    }

    public List<Dieta> listarTodas(){
        return dietaRepository.findAll();
    }

    public Optional<Dieta> buscarPorId(Long id){
        return  dietaRepository.findById(id);
    }

    public Dieta salvar(Dieta dieta){
        return dietaRepository.save(dieta);
    }

    public void deletar(Long id) {
        dietaRepository.deleteById(id);
    }

    public Dieta atualizar(Long id, Dieta dietaAtualizada){
        return  dietaRepository.findById(id).map(d -> {
            d.setDescricao(dietaAtualizada.getDescricao());
            d.setNome(dietaAtualizada.getNome());
            d.setTipo(dietaAtualizada.getTipo());
            d.setObjetivoDieta(dietaAtualizada.getObjetivoDieta());
            d.setObservacao(dietaAtualizada.getObservacao());
            return  dietaRepository.save(d);
        }).orElseThrow(() -> new RuntimeException("Dieta não encontrada"));
    }
}
