package br.com.nutritionapp.backend.services.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
    public class UsuarioRankingDTO {
        private Long idUsuario;
        private String nome;
        private int totalPontos;


    public UsuarioRankingDTO(Long idUsuario, String nome, Long totalPontos) {
        this.idUsuario = idUsuario;
        this.nome = nome;
        this.totalPontos = Math.toIntExact(totalPontos);
    }

    }



