package br.com.nutritionapp.backend.repositories;

import br.com.nutritionapp.backend.models.DadosSmartband;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface DadosSmartbandRepository extends JpaRepository<DadosSmartband, Long> {

    List<DadosSmartband> findByUsuarioIdUsuarioAndDataBetween(Long usuarioId, LocalDate inicio, LocalDate fim);
}
