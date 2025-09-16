package br.com.nutritionapp.backend.models;

import br.com.nutritionapp.backend.models.enums.Objetivo;
import br.com.nutritionapp.backend.models.enums.StatusDesafio;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Data
@Entity
public class Desafio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDesafio;

    private String titulo;                      // Nome do desafio
    private String descricao;                   // Explicação
    private LocalDate dataInicial;
    private LocalDate dataFinal;
    private LocalTime horarioEnvioMensagens;    // Envio diário de dicas, por exemplo

    @Enumerated(EnumType.STRING)
    private Objetivo objetivo;                  // Enum: EMAGRECER, GANHAR_MASSA, etc.

    @Enumerated(EnumType.STRING)
    private StatusDesafio status;

    private String meta;                        // Exemplo: "Perder 3kg", "Evitar açúcar por 15 dias"

    @ManyToOne
    @JoinColumn(name = "dieta_id")
    private Dieta dieta;                        // Dieta usada no desafio

    @ManyToMany
    @JoinTable(
            name = "usuarios_desafio",
            joinColumns = @JoinColumn(name = "desafio_id"),
            inverseJoinColumns = @JoinColumn(name = "usuario_id")
    )
    private List<Usuario> participantes;

    private double pesoInicial;
    private double pesoAtual;

    public Desafio(Long idDesafio) {
    }
    public Desafio() {
    }
}

