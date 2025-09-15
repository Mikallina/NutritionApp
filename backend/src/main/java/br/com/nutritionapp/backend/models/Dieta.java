package br.com.nutritionapp.backend.models;

import br.com.nutritionapp.backend.models.enums.Objetivo;
import br.com.nutritionapp.backend.models.enums.TipoDieta;
import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity
public class Dieta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDieta;

    private String nome;
    private String descricao;
    private String observacao;

    @Enumerated(EnumType.STRING)
    private Objetivo objetivoDieta;

    @Enumerated(EnumType.STRING)
    private TipoDieta tipo;
}
