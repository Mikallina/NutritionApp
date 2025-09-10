package br.com.nutritionapp.backend.models;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Entity
public class Desafio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDesafio;

    private String titulo;
    private String descricao;

    private LocalDate dataInicial;
    private LocalDate dataFinal;

    private LocalTime horarioEnvioMensagens;

    @ManyToOne
    @JoinColumn(name = "dieta_id")
    private Dieta dieta;
}
