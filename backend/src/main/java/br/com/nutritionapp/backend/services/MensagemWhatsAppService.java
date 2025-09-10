package br.com.nutritionapp.backend.services;

import br.com.nutritionapp.backend.models.MensagemDesafio;
import org.springframework.stereotype.Service;

@Service
public class MensagemWhatsAppService {

    public void enviarMensagemSimulada(MensagemDesafio mensagem) {
        // Aqui vai a lógica real futuramente
        System.out.println("📲 [WHATSAPP SIMULADO]");
        System.out.println("Título: " + mensagem.getTitulo());
        System.out.println("Conteúdo: " + mensagem.getConteudo());
    }
}
