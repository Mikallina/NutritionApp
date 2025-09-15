package br.com.nutritionapp.backend.services;

import br.com.nutritionapp.backend.models.Recompensa;
import br.com.nutritionapp.backend.models.Usuario;
import br.com.nutritionapp.backend.models.UsuarioRecompensa;
import br.com.nutritionapp.backend.repositories.UsuarioRecompensaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class UsuarioRecompensaService {

    private final UsuarioRecompensaRepository repository;

    public UsuarioRecompensaService(UsuarioRecompensaRepository repository) {
        this.repository = repository;
    }

    public UsuarioRecompensa concederRecompensa(Long idUsuario, Long idRecompensa) {
        UsuarioRecompensa ur = new UsuarioRecompensa();
        ur.setUsuario(new Usuario(idUsuario)); // mock
        ur.setRecompensa(new Recompensa(idRecompensa)); // mock
        ur.setDataRecebimento(LocalDate.now());
        return repository.save(ur);
    }

    public List<UsuarioRecompensa> listarRecompensasDoUsuario(Long idUsuario) {
        return repository.findByUsuarioIdUsuario(idUsuario);
    }
}