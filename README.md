# 📦 Projeto: Sistema de Nutrição com Backend em Java (Spring Boot)

Este projeto é um sistema completo para acompanhamento de dietas e desafios nutricionais, composto por:

- **📲 App Android (Cliente)** — Para os usuários/pacientes
- **💻 Aplicativo Desktop (Admin)** — Para o nutricionista controlar tudo
- **🌐 Backend (Spring Boot)** — API REST central para todos os dados e regras

---

## 🧱 Arquitetura Geral
```
[ App Android ] <----> [ API Spring Boot ] <----> [ App Desktop (Admin) ]
|
v
[ Banco de Dados MySQL ]
```

---

## ✅ Tecnologias Utilizadas

- **Backend:** Java 17, Spring Boot 3, Spring Web, Spring Data JPA, MySQL
- **Banco de Dados:** MySQL
- **Desktop App:** JavaFX (Java 17)
- **Mobile App:** Android (Java)
- **API externa (futuro):** Twilio ou 360Dialog para envio de WhatsApp

---

## ✅ Etapas do Projeto

### ✅ Fase 1 – Backend Spring Boot (Concluindo)

- [x] Criado com Spring Initializr
- [x] Conectado ao banco MySQL
- [x] Entidades:
    - [x] `User`
    - [x] `Diet`
    - [x] `Challenge`
- [x] Repositórios JPA
- [x] Endpoints REST:
    - [x] `/api/users` (GET, POST)
    - [x] `/api/challenges` (GET, POST)
- [ ] Associar dietas a usuários via endpoint
- [ ] Endpoint para enviar mensagem de desafio (integração WhatsApp)

---

### 🔜 Fase 2 – Desktop Admin (JavaFX)

- [ ] Criar interface JavaFX
- [ ] Tela de login do administrador (hardcoded ou JWT)
- [ ] Tela com listagem e cadastro de usuários
- [ ] Tela para criar/editar dietas
- [ ] Tela para criar desafios
- [ ] Envio de mensagem para usuários (chamada REST para backend)

---

### 🔜 Fase 3 – App Android (Java)

- [ ] Tela de login
- [ ] Visualizar dieta do dia
- [ ] Visualizar desafio da semana
- [ ] Botão para abrir WhatsApp com mensagem

---

## 🗃 Estrutura de Pastas (Backend)
```
nutrition-backend/
├── src/
│ ├── main/
│ │ ├── java/com/nutritionapp/backend/
│ │ │ ├── controllers/
│ │ │ ├── models/
│ │ │ ├── repositories/
│ │ │ └── NutritionBackendApplication.java
│ └── resources/
│ └── application.properties
├── README.md
└── .gitignore

```

---

## 🔐 Futuro

- [ ] Implementar autenticação JWT com Spring Security (admin)
- [ ] Logs e monitoramento com Spring Boot Actuator
- [ ] Documentação da API com Swagger (springdoc-openapi)

---

## 📌 Observações

- A estrutura segue o padrão MVC.
- Todo acesso ao banco é via Spring Data JPA.
- APIs seguem estilo REST com JSON.
- Banco MySQL precisa estar rodando localmente com o banco `nutrition_db`.

---

## 🏁 Iniciando o Projeto Localmente

1. Crie o banco de dados:

```sql
CREATE DATABASE nutrition_db;

````
2. Configure application.properties com seu usuário e senha.

3.  Execute o projeto com IntelliJ (classe NutritionBackendApplication).