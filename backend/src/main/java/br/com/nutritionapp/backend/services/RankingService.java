package br.com.nutritionapp.backend.services;

import br.com.nutritionapp.backend.models.Ranking;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class RankingService {

    private final List<Ranking> rankings = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong();

    public List<Ranking> listar() {
        return rankings;
    }

    public void salvar(Ranking ranking) {
        if (ranking.getIdRanking() == null) {
            ranking.setIdRanking(idCounter.incrementAndGet());
            rankings.add(ranking);
        } else {
            rankings.stream()
                    .filter(r -> r.getIdRanking().equals(ranking.getIdRanking()))
                    .findFirst()
                    .ifPresent(existing -> {
                        existing.setUsuario(ranking.getUsuario());
                        existing.setPontuacao(ranking.getPontuacao());
                    });
        }
    }

    public Ranking buscarPorId(Long id) {
        return rankings.stream()
                .filter(r -> r.getIdRanking().equals(id))
                .findFirst()
                .orElse(null);
    }
}