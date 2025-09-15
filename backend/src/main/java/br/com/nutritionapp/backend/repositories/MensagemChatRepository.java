package br.com.nutritionapp.backend.repositories;

import br.com.nutritionapp.backend.models.MensagemChat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MensagemChatRepository extends JpaRepository<MensagemChat, Long> {
    List<MensagemChat> findByDesafioIdDesafioOrderByDataEnvioAsc(Long desafioId);
}