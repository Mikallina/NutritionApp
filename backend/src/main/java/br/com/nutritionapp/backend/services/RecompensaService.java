package br.com.nutritionapp.backend.services;

import br.com.nutritionapp.backend.models.Recompensa;
import br.com.nutritionapp.backend.repositories.RecompensaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecompensaService {

    private final RecompensaRepository repository;

    public RecompensaService(RecompensaRepository repository) {
        this.repository = repository;
    }

    public Recompensa salvar(Recompensa recompensa) {
        return repository.save(recompensa);
    }

    public List<Recompensa> listarTodas() {
        return repository.findAll();
    }

    public Recompensa buscarPorId(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Recompensa não encontrada"));
    }
}
