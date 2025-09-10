package br.com.nutritionapp.backend.controllers;

import br.com.nutritionapp.backend.models.Dieta;
import br.com.nutritionapp.backend.models.Usuario;
import br.com.nutritionapp.backend.models.enums.TipoDieta;
import br.com.nutritionapp.backend.repositories.DietaRepository;
import br.com.nutritionapp.backend.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dietas")
public class DietaController {


    private final DietaRepository dietaRepository;


    private final UsuarioRepository usuarioRepository;

    public DietaController(DietaRepository dietaRepository, UsuarioRepository usuarioRepository) {
        this.dietaRepository = dietaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping
    public List<Dieta> listarTodas() {
        return dietaRepository.findAll();
    }

    @GetMapping("/tipo/{tipo}")
    public List<Dieta> listarPorTipo(@PathVariable TipoDieta tipo) {
        return dietaRepository.findByTipo(tipo);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Dieta> buscarPorId(@PathVariable Long id) {
        return dietaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Dieta> criar(@RequestBody Dieta dieta) {
        // Valida usuários existentes
        List<Usuario> usuariosValidos = usuarioRepository.findAllById(
                dieta.getParticipantes().stream().map(Usuario::getIdUsuario).toList()
        );
        dieta.setParticipantes(usuariosValidos);

        Dieta salva = dietaRepository.save(dieta);
        return ResponseEntity.ok(salva);
    }
}
