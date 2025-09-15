package br.com.nutritionapp.backend.models;


import br.com.nutritionapp.backend.models.enums.CategoriaAlimento;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class Alimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAlimento;

    @Enumerated(EnumType.STRING)
    private CategoriaAlimento categoria;

    private String nomeAlimento;
    private String medida;

    private Double calorias;
    private Double peso;

    @ManyToMany
    private List<Alimento> alimentos;


    // private Double carboidratos;
    // private Double proteinas;
    // private Double gordura;



}
