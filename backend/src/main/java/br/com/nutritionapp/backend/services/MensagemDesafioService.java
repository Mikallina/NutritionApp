package br.com.nutritionapp.backend.services;

import br.com.nutritionapp.backend.models.Desafio;
import br.com.nutritionapp.backend.models.MensagemDesafio;
import br.com.nutritionapp.backend.repositories.DesafioRepository;
import br.com.nutritionapp.backend.repositories.MensagemDesafioRepository;
import br.com.nutritionapp.backend.repositories.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MensagemDesafioService {

    private final MensagemDesafioRepository repository;
    private final DesafioRepository desafioRepository;
    private final UsuarioRepository usuarioRepository;

    public MensagemDesafioService(MensagemDesafioRepository repository,
                                  DesafioRepository desafioRepository,
                                  UsuarioRepository usuarioRepository) {
        this.repository = repository;
        this.desafioRepository = desafioRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public List<MensagemDesafio> listarTodas() {
        return repository.findAll();
    }

    public MensagemDesafio buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mensagem não encontrada"));
    }

    public MensagemDesafio salvar(MensagemDesafio mensagem) {
        // validações
        if (mensagem.getDesafio() == null || mensagem.getDesafio().getIdDesafio() == null) {
            throw new IllegalArgumentException("Desafio deve ser especificado");
        }
        // opcional: verificar se desafio existe
        Desafio desafio = desafioRepository.findById(mensagem.getDesafio().getIdDesafio())
                .orElseThrow(() -> new RuntimeException("Desafio não existe"));

        mensagem.setDesafio(desafio);

        // opcional: carregar destinatários (ex: se IDs foram enviados)
        // usuarioRepository.findById(...) etc.

        return repository.save(mensagem);
    }

    public MensagemDesafio atualizar(Long id, MensagemDesafio mensagemAtualizada) {
        MensagemDesafio m = buscarPorId(id);
        m.setTitulo(mensagemAtualizada.getTitulo());
        m.setConteudo(mensagemAtualizada.getConteudo());
        m.setDataEnvio(mensagemAtualizada.getDataEnvio());
        m.setTipoMensagem(mensagemAtualizada.getTipoMensagem());
        // se quiser permitir alterar destinatários:
        m.setDestinatarios(mensagemAtualizada.getDestinatarios());
        return repository.save(m);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    public void marcarComoEnviada(Long id) {
        MensagemDesafio m = buscarPorId(id);
        m.setEnviada(true);
        repository.save(m);
    }
}
