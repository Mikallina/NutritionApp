package br.com.nutritionapp.backend.services;

import br.com.nutritionapp.backend.models.MensagemDesafio;
import br.com.nutritionapp.backend.repositories.MensagemDesafioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SchedulerService {

    @Autowired
    private MensagemDesafioRepository mensagemRepository;

    @Autowired
    private MensagemWhatsAppService whatsappService;

    // Executa a cada minuto
    @Scheduled(cron = "0 * * * * *") // a cada minuto
    public void verificarMensagensParaEnvio() {
        LocalDateTime agora = LocalDateTime.now().withSecond(0).withNano(0);

        List<MensagemDesafio> mensagens = mensagemRepository.findAll();

        mensagens.stream()
                .filter(msg -> !msg.isEnviada()) // apenas não enviadas
                .filter(msg -> msg.getDataEnvio().withSecond(0).withNano(0).equals(agora))
                .forEach(msg -> {
                    whatsappService.enviarMensagemSimulada(msg);
                    msg.setEnviada(true);
                    mensagemRepository.save(msg); // Atualiza no banco
                });
    }

    private void simularEnvio(MensagemDesafio msg) {
        System.out.println("📩 Enviando mensagem do desafio:");
        System.out.println("Título: " + msg.getTitulo());
        System.out.println("Conteúdo: " + msg.getConteudo());
        System.out.println("Para participantes do desafio ID: " + msg.getDesafio().getIdDesafio());
        System.out.println("Horário: " + msg.getDataEnvio());
        System.out.println("--------------------------------------------------");
    }
}
