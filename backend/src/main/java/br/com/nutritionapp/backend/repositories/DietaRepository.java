package br.com.nutritionapp.backend.repositories;

import br.com.nutritionapp.backend.models.Dieta;
import br.com.nutritionapp.backend.models.enums.TipoDieta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DietaRepository extends JpaRepository <Dieta,Long> {
    List<Dieta> findByTipo(TipoDieta tipoDieta);
}
