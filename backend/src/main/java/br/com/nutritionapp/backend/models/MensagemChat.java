package br.com.nutritionapp.backend.models;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
public class MensagemChat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Desafio desafio;

    @ManyToOne
    private Usuario usuario;

    private String conteudo;

    private LocalDateTime dataEnvio;
}
