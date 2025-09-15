package br.com.nutritionapp.backend.repositories;

import br.com.nutritionapp.backend.models.UsuarioRecompensa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UsuarioRecompensaRepository extends JpaRepository<UsuarioRecompensa, Long> {
    List<UsuarioRecompensa> findByUsuarioIdUsuario(Long idUsuario);
}
