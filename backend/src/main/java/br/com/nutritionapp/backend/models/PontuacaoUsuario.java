package br.com.nutritionapp.backend.models;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
public class PontuacaoUsuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Usuario usuario;

    @ManyToOne
    private Desafio desafio;

    private int pontos;

    private String motivo; // Ex: "Check-in", "Meta batida", etc.

    private LocalDate dataRegistro;
}
