package br.com.nutritionapp.backend.services;

import br.com.nutritionapp.backend.models.Desafio;
import br.com.nutritionapp.backend.models.MensagemChat;
import br.com.nutritionapp.backend.models.Usuario;
import br.com.nutritionapp.backend.repositories.MensagemChatRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MensagemChatService {
    private final MensagemChatRepository repository;

    public MensagemChatService(MensagemChatRepository repository) {
        this.repository = repository;
    }

    public MensagemChat enviarMensagem(Long usuarioId, Long desafioId, String conteudo) {
        MensagemChat msg = new MensagemChat();
        msg.setUsuario(new Usuario(usuarioId));
        msg.setDesafio(new Desafio(desafioId));
        msg.setConteudo(conteudo);
        msg.setDataEnvio(LocalDateTime.now());
        return repository.save(msg);
    }

    public List<MensagemChat> listarMensagensPorDesafio(Long desafioId) {
        return repository.findByDesafioIdDesafioOrderByDataEnvioAsc(desafioId);
    }
}
