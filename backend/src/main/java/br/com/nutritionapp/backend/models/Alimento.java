package br.com.nutritionapp.backend.models;


import br.com.nutritionapp.backend.models.enums.CategoriaAlimento;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Alimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAlimento;

    @Enumerated(EnumType.STRING)
    private CategoriaAlimento categoriaAlimento;

    private String nomeAlimento;
    private String medida;

    private String calorias;
    private Double peso;

    // private Double carboidratos;
    // private Double proteinas;
    // private Double gordura;



}
