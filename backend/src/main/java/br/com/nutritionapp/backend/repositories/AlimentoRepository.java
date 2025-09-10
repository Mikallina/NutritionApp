package br.com.nutritionapp.backend.repositories;

import br.com.nutritionapp.backend.models.Alimento;
import br.com.nutritionapp.backend.models.enums.CategoriaAlimento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlimentoRepository extends JpaRepository<Alimento, Long> {
   List<Alimento> findByCaloriasLessThanEqual(Double maxCalorias);

   List<Alimento> findByCategoria(CategoriaAlimento categoria);
}

