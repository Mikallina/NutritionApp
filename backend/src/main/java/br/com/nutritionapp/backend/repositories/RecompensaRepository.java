package br.com.nutritionapp.backend.repositories;

import br.com.nutritionapp.backend.models.Recompensa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecompensaRepository extends JpaRepository<Recompensa, Long> {
}