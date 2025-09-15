package br.com.nutritionapp.backend.services;

import br.com.nutritionapp.backend.models.Alimento;
import br.com.nutritionapp.backend.models.enums.CategoriaAlimento;
import br.com.nutritionapp.backend.repositories.AlimentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlimentoService {

    private final AlimentoRepository alimentoRepository;

    public AlimentoService(AlimentoRepository alimentoRepository) {
        this.alimentoRepository = alimentoRepository;
    }

    public List<Alimento> listarTodos(){
        return  alimentoRepository.findAll();
    }

    public List<Alimento> buscarPorCategoria(String categoria){
        return  alimentoRepository.findByCategoria(CategoriaAlimento.valueOf(categoria));
    }

    public Optional<Alimento> buscarPorId(Long id){
        return alimentoRepository.findById(id);
    }

    public Alimento salvar(Alimento alimento){
        return  alimentoRepository.save(alimento);
    }

    public void deletar(Long id) {
        alimentoRepository.deleteById(id);
    }

    public Alimento atualizar(Long id, Alimento alimentoAtualizado){
        return alimentoRepository.findById(id).map(d -> {
            d.setNomeAlimento(alimentoAtualizado.getNomeAlimento());
            d.setAlimentos(alimentoAtualizado.getAlimentos());
            d.setCategoria(alimentoAtualizado.getCategoria());
            d.setPeso(alimentoAtualizado.getPeso());
            d.setCalorias(alimentoAtualizado.getCalorias());
            d.setMedida(alimentoAtualizado.getMedida());
            return  alimentoRepository.save(d);
        }).orElseThrow(() -> new RuntimeException("Alimento Não encontrado"));
    }
}
