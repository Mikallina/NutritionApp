package br.com.nutritionapp.backend.services;


import br.com.nutritionapp.backend.models.DadosSmartband;
import br.com.nutritionapp.backend.repositories.DadosSmartbandRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class DadosSmartbandService {

    private final DadosSmartbandRepository dadosSmartbandRepository;

    public DadosSmartbandService(DadosSmartbandRepository dadosSmartbandRepository) {
        this.dadosSmartbandRepository = dadosSmartbandRepository;
    }


    public List<DadosSmartband> buscarPorUsuarioEPeriodo(Long usuarioId, LocalDate inicio, LocalDate fim) {
        return dadosSmartbandRepository.findByUsuarioIdUsuarioAndDataBetween(usuarioId, inicio, fim);
    }
    public DadosSmartband salvar(DadosSmartband dados) {
        return dadosSmartbandRepository.save(dados);
    }
}
