package br.com.nutritionapp.backend.repositories;

import br.com.nutritionapp.backend.models.Desafio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DesafioRepository extends JpaRepository<Desafio, Long> {
}
