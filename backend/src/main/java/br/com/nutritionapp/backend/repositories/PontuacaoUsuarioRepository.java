package br.com.nutritionapp.backend.repositories;

import br.com.nutritionapp.backend.models.PontuacaoUsuario;
import br.com.nutritionapp.backend.services.dto.UsuarioRankingDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PontuacaoUsuarioRepository extends JpaRepository<PontuacaoUsuario, Long> {
    @Query("SELECT new br.com.nutritionapp.backend.services.dto.UsuarioRankingDTO(p.usuario.idUsuario, p.usuario.nome, SUM(p.pontos)) " +
            "FROM PontuacaoUsuario p WHERE p.desafio.idDesafio = :desafioId " +
            "GROUP BY p.usuario.idUsuario, p.usuario.nome " +
            "ORDER BY SUM(p.pontos) DESC")
    List<UsuarioRankingDTO> findRankingByDesafio(@Param("desafioId") Long desafioId);


}
