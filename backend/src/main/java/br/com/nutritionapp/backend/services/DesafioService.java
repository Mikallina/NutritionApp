package br.com.nutritionapp.backend.services;

import br.com.nutritionapp.backend.models.Desafio;
import br.com.nutritionapp.backend.repositories.DesafioRepository;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;
@Service
public class DesafioService {

    private final DesafioRepository desafioRepository;

    public DesafioService(DesafioRepository desafioRepository) {
        this.desafioRepository = desafioRepository;
    }

    public List<Desafio> listarTodos() {
        return desafioRepository.findAll();
    }

    public Optional<Desafio> buscarPorId(Long id) {
        return desafioRepository.findById(id);
    }

    @Transactional
    public Desafio salvar(Desafio desafio) {
        if (desafio == null) {
            throw new IllegalArgumentException("Desafio não pode ser nulo");
        }

        return desafioRepository.save(desafio);
    }

    @Transactional
    public void deletar(Long id) {
        if (!desafioRepository.existsById(id)) {
            throw new RuntimeException("Desafio com id " + id + " não encontrado");
        }
        desafioRepository.deleteById(id);
    }

    @Transactional
    public Desafio atualizar(Long id, Desafio desafioAtualizado) {
        return desafioRepository.findById(id).map(d -> {
            d.setTitulo(desafioAtualizado.getTitulo());
            d.setDescricao(desafioAtualizado.getDescricao());
            d.setDataInicial(desafioAtualizado.getDataInicial());
            d.setDataFinal(desafioAtualizado.getDataFinal());
            d.setObjetivo(desafioAtualizado.getObjetivo());
            d.setMeta(desafioAtualizado.getMeta());
            d.setHorarioEnvioMensagens(desafioAtualizado.getHorarioEnvioMensagens());
            d.setStatus(desafioAtualizado.getStatus());

            // d.setParticipantes(desafioAtualizado.getParticipantes()); // opcional se quiser atualizar
            return desafioRepository.save(d);
        }).orElseThrow(() -> new RuntimeException("Desafio não encontrado com ID: " + id));
    }
}