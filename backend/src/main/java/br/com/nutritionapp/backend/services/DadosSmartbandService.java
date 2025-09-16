package br.com.nutritionapp.backend.services;


import br.com.nutritionapp.backend.models.DadosSmartband;
import br.com.nutritionapp.backend.repositories.DadosSmartbandRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.time.LocalDate;
import java.util.List;

@Service
public class DadosSmartbandService {

    private final DadosSmartbandRepository dadosSmartbandRepository;

    public DadosSmartbandService(DadosSmartbandRepository dadosSmartbandRepository) {
        this.dadosSmartbandRepository = dadosSmartbandRepository;
    }


    public List<DadosSmartband> buscarPorUsuarioEPeriodo(Long usuarioId, LocalDate inicio, LocalDate fim) {
        if (usuarioId == null || inicio == null || fim == null) {
            throw new IllegalArgumentException("Parâmetros inválidos para busca de dados da smartband.");
        }

        return dadosSmartbandRepository.findByUsuarioIdUsuarioAndDataBetween(usuarioId, inicio, fim);
    }

    @Transactional
    public DadosSmartband salvar(DadosSmartband dados) {
        if (dados == null || dados.getUsuario() == null || dados.getData() == null) {
            throw new IllegalArgumentException("Dados de smartband inválidos.");
        }

        return dadosSmartbandRepository.save(dados);
    }

}
