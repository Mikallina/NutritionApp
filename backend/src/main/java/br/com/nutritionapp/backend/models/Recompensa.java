package br.com.nutritionapp.backend.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Recompensa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String descricao;

    private String tipo; // "Badge", "Cupom", etc.
    private String imagemUrl; // opcional

    public Recompensa(Long idRecompensa) {
    }
}
