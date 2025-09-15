package br.com.nutritionapp.backend.services;

import br.com.nutritionapp.backend.models.Desafio;
import br.com.nutritionapp.backend.repositories.DesafioRepository;
import org.springframework.stereotype.Service;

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

    public Desafio salvar(Desafio desafio) {
        return desafioRepository.save(desafio);
    }

    public void deletar(Long id) {
        desafioRepository.deleteById(id);
    }

    public Desafio atualizar(Long id, Desafio desafioAtualizado) {
        return desafioRepository.findById(id).map(d -> {
            d.setTitulo(desafioAtualizado.getTitulo());
            d.setDescricao(desafioAtualizado.getDescricao());
            d.setDataInicial(desafioAtualizado.getDataInicial());
            d.setDataFinal(desafioAtualizado.getDataFinal());
            d.setObjetivo(desafioAtualizado.getObjetivo());
            d.setMeta(desafioAtualizado.getMeta());
            return desafioRepository.save(d);
        }).orElseThrow(() -> new RuntimeException("Desafio não encontrado"));
    }
}