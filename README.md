# 💪 Plataforma de Desafios de Emagrecimento

Uma aplicação para criação e gestão de desafios de emagrecimento com recursos de gamificação, comunidade e monitoramento por smartbands.

---

## 🔥 Funcionalidades Implementadas

- ✅ Cadastro de desafios, metas e participantes
- ✅ Envio programado de mensagens motivacionais
- ✅ Gamificação com sistema de pontuação por ações
- ✅ Ranking de participantes por desafio
- ✅ Recompensas por metas batidas
- ✅ Chat/comunidade entre participantes
- ✅ Integração com smartbands (dados físicos)

---

## 🧱 Estrutura do Projeto

### 📁 Entidades (JPA)

| Entidade              | Função                                                       |
|-----------------------|--------------------------------------------------------------|
| `Desafio`             | Representa o desafio em si                                   |
| `Usuario`             | Participantes do desafio                                     |
| `Dieta`, `Alimento`   | Planejamento nutricional (opcional)                          |
| `MensagemDesafio`     | Mensagens diárias automáticas do desafio                     |
| `PontuacaoUsuario`    | Armazena pontuação do usuário por ação                       |
| `Recompensa`          | Define uma recompensa possível (badge, prêmio, etc.)         |
| `UsuarioRecompensa`   | Liga recompensa a um usuário                                 |
| `MensagemChat`        | Representa uma mensagem no chat da comunidade                |
| `DadosSmartband`      | Dados importados de dispositivos inteligentes                |

---

### 🧠 Serviços

Camada responsável pelas regras de negócio:

- `PontuacaoUsuarioService`: adiciona pontos e gera ranking
- `MensagemChatService`: salva e recupera mensagens
- `RecompensaService`: cria e lista recompensas
- `UsuarioRecompensaService`: concede e lista recompensas de um usuário
- `DadosSmartbandService`: salva e consulta dados de dispositivos

---

### 🌐 Endpoints REST

| Recurso                          | Caminho base                 |
|----------------------------------|------------------------------|
| Pontuação / Ranking              | `/api/pontuacoes`           |
| Recompensas                      | `/api/recompensas`          |
| Recompensas do usuário           | `/api/usuario-recompensas`  |
| Chat entre participantes         | `/api/chat`                 |
| Dados de Smartband               | `/api/smartband`            |

---

### 🧾 Exemplo de DTO

```java
@Data
@AllArgsConstructor
public class UsuarioRankingDTO {
    private Long idUsuario;
    private String nome;
    private Long totalPontos;
}
```
### 🚀 Próximos Passos

- Integração com Fitbit / Google Fit / Apple Health
- Upload de fotos do progresso
- Feed diário de atividades
- Painel administrativo (web)
- Frontend (React, Angular, Flutter...)
- Deploy na nuvem (Heroku, Render, AWS)

### 🛠️ Tecnologias

- Java 17+
- Spring Boot 3
- Spring Data JPA
- Hibernate
- Lombok
- MySql
- REST API

### 👨‍💻 Desenvolvedor
Michelle do Carmo Borges