package br.com.nutritionapp.backend.services.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MensagemDesafioDTO {
    private Long id;
    private String titulo;
    private String conteudo;
    private LocalDateTime dataEnvio;
    private boolean enviada;
    private Long desafioId;
    private String tipoMensagem;
}
