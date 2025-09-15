package br.com.nutritionapp.backend.repositories;

import br.com.nutritionapp.backend.models.Desafio;
import br.com.nutritionapp.backend.models.MensagemDesafio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface MensagemDesafioRepository extends JpaRepository<MensagemDesafio, Long> {
    List<MensagemDesafio> findByDesafio(Desafio desafio);
}