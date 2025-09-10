package br.com.nutritionapp.backend.controllers;


import br.com.nutritionapp.backend.models.Usuario;
import br.com.nutritionapp.backend.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping
    public List<Usuario> getAll(){
        return usuarioRepository.findAll();
    }

    @PostMapping
    public Usuario inserir(@RequestBody Usuario usuario){
        return usuarioRepository.save(usuario);
    }

    @GetMapping("/{idUsuario}")
    public ResponseEntity<Usuario> getById(@PathVariable Long idUsuario){
        return usuarioRepository.findById(idUsuario).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

}
