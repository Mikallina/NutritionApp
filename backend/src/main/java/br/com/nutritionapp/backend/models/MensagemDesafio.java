package br.com.nutritionapp.backend.models;

import br.com.nutritionapp.backend.models.enums.TipoMensagem;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
public class MensagemDesafio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String conteudo;
    private LocalDateTime dataEnvio;         // quando enviar
    @Column(nullable = false)
    private boolean enviada = false;          // se já foi enviada
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "desafio_id")
    private Desafio desafio;
    @ManyToMany
    private List<Usuario> destinatarios;
    @Enumerated(EnumType.STRING)
    private TipoMensagem tipoMensagem;
}
