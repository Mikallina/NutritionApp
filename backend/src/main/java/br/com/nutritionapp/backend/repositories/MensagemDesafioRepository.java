package br.com.nutritionapp.backend.repositories;

import br.com.nutritionapp.backend.models.Desafio;
import br.com.nutritionapp.backend.models.MensagemDesafio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MensagemDesafioRepository extends JpaRepository<MensagemDesafio, Long> {
    List<MensagemDesafio> findByDesafio(Desafio desafio);
}