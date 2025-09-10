package br.com.nutritionapp.backend.repositories;

import br.com.nutritionapp.backend.models.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
