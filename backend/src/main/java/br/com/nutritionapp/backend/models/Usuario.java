package br.com.nutritionapp.backend.models;

import br.com.nutritionapp.backend.models.enums.Objetivo;
import br.com.nutritionapp.backend.models.enums.Sexo;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idUsuario;

    //Informações Pessoais
    private String nome;
    private String telefone;
    private String email;
    private LocalDate dataNascimento;

    //Dados Físicos
    private Double altura;
    private Double peso;

    @Enumerated(EnumType.STRING)
    private Sexo sexo;

    @Enumerated(EnumType.STRING)
    private Objetivo objetivo;

    @OneToOne(mappedBy = "usuario", cascade = CascadeType.ALL)
    private Dieta dieta;
}
