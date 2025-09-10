package br.com.nutritionapp.backend.models;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
public class MensagemDesafio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String conteudo;

    private LocalDateTime dataEnvio;

    @Column(nullable = false)
    private boolean enviada = false;

    @ManyToOne
    @JoinColumn(name = "desafio_id")
    private Desafio desafio;
}
