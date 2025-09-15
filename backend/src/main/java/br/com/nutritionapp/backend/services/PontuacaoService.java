package br.com.nutritionapp.backend.services;

import br.com.nutritionapp.backend.models.Desafio;
import br.com.nutritionapp.backend.models.PontuacaoUsuario;
import br.com.nutritionapp.backend.models.Usuario;
import br.com.nutritionapp.backend.repositories.PontuacaoUsuarioRepository;
import br.com.nutritionapp.backend.services.dto.UsuarioRankingDTO;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PontuacaoService {

    private final PontuacaoUsuarioRepository repository;

    public PontuacaoService(PontuacaoUsuarioRepository pontuacaoUsuarioRepository, PontuacaoUsuarioRepository repository) {
        this.repository = repository;
    }

    public List<UsuarioRankingDTO> getRankingPorDesafio(Long desafioId) {
        return repository.findRankingByDesafio(desafioId);
    }

    public PontuacaoUsuario adicionarPontuacao(Long usuarioId, Long desafioId, int pontos, String motivo) {
        PontuacaoUsuario p = new PontuacaoUsuario();
        p.setUsuario(new Usuario(usuarioId));      // mock id
        p.setDesafio(new Desafio(desafioId));      // mock id
        p.setPontos(pontos);
        p.setMotivo(motivo);
        p.setDataRegistro(LocalDate.now());
        return repository.save(p);
    }

    public List<UsuarioRankingDTO> obterRankingPorDesafio(Long desafioId) {
        return repository.findRankingByDesafio(desafioId);
    }
}
