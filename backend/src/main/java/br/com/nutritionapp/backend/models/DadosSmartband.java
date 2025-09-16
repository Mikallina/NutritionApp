package br.com.nutritionapp.backend.models;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
public class DadosSmartband {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private Usuario usuario;
    private LocalDate data;
    private Integer passos;
    private Double caloriasQueimadas;
    private Integer minutosAtivo;
    private Double frequenciaCardiacaMedia;
    private String origem; // "Fitbit", "Xiaomi", etc.
}
