package br.com.nutritionapp.backend.models;

import br.com.nutritionapp.backend.models.enums.Objetivo;
import br.com.nutritionapp.backend.models.enums.TipoDieta;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
public class Dieta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDieta;

    private String nome;
    private String descricao;

    @Enumerated(EnumType.STRING)
    private Objetivo objetivoDieta;

    private LocalDateTime inicio;
    private LocalDateTime fim;

    @Enumerated(EnumType.STRING)
    private TipoDieta tipo;

    @ManyToMany
    @JoinTable(
            name = "usuarios_dieta",
            joinColumns = @JoinColumn(name = "dieta_id"),
            inverseJoinColumns = @JoinColumn(name = "usuario_id")
    )
    private List<Usuario> participantes;
}
