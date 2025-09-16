package br.com.nutritionapp.backend.controllers;

import br.com.nutritionapp.backend.models.MensagemDesafio;
import br.com.nutritionapp.backend.models.enums.TipoMensagem;
import br.com.nutritionapp.backend.services.DesafioService;
import br.com.nutritionapp.backend.services.MensagemDesafioService;
import br.com.nutritionapp.backend.services.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/mensagens")
public class MensagemDesafioViewController {

    private final MensagemDesafioService mensagemService;
    private final DesafioService desafioService;
    private final UsuarioService usuarioService;

    public MensagemDesafioViewController(MensagemDesafioService mensagemService,
                                         DesafioService desafioService,
                                         UsuarioService usuarioService) {
        this.mensagemService = mensagemService;
        this.desafioService = desafioService;
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("mensagens", mensagemService.listarTodas());
        return "mensagens/listar";
    }

    @GetMapping("/nova")
    public String nova(Model model) {
        model.addAttribute("mensagemDesafio", new MensagemDesafio());
        model.addAttribute("desafios", desafioService.listarTodos());
        model.addAttribute("usuarios", usuarioService.listarTodos());
        model.addAttribute("tipos", TipoMensagem.values());
        return "mensagens/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute MensagemDesafio mensagemDesafio) {
        mensagemService.salvar(mensagemDesafio);
        return "redirect:/mensagens";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        MensagemDesafio m = mensagemService.buscarPorId(id);
        model.addAttribute("mensagemDesafio", m);
        model.addAttribute("desafios", desafioService.listarTodos());
        model.addAttribute("usuarios", usuarioService.listarTodos());
        model.addAttribute("tipos", TipoMensagem.values());
        return "mensagens/form";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        mensagemService.deletar(id);
        return "redirect:/mensagens";
    }

    @PostMapping("/marcarEnviada/{id}")
    public String marcarEnviada(@PathVariable Long id) {
        mensagemService.marcarComoEnviada(id);
        return "redirect:/mensagens";
    }
}

