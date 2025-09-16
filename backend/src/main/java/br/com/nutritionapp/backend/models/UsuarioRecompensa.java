package br.com.nutritionapp.backend.models;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
public class UsuarioRecompensa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idUsuarioRecompensa;

    @ManyToOne
    private Usuario usuario;

    @ManyToOne
    private Recompensa recompensa;

    private LocalDate dataRecebimento;
}

