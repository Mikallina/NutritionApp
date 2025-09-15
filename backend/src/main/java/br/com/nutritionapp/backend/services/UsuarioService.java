package br.com.nutritionapp.backend.services;


import br.com.nutritionapp.backend.models.Usuario;
import br.com.nutritionapp.backend.repositories.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;


    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> buscarPorId(Long id){
        return usuarioRepository.findById(id);
    }

    public Usuario salvar(Usuario usuario){
        return usuarioRepository.save(usuario);
    }

    public void deletar(Long id){
        usuarioRepository.deleteById(id);
    }

    public Usuario atualizar(Long id, Usuario usuarioAtualizado){
        return usuarioRepository.findById(id).map(d ->{
            d.setNome(usuarioAtualizado.getNome());
            d.setEmail(usuarioAtualizado.getEmail());
            d.setTelefone(usuarioAtualizado.getTelefone());
            d.setDataNascimento(usuarioAtualizado.getDataNascimento());
            d.setPeso(usuarioAtualizado.getPeso());
            d.setAltura(usuarioAtualizado.getAltura());
            d.setSexo(usuarioAtualizado.getSexo());
            return usuarioRepository.save(d);
        }).orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
    }
 }
