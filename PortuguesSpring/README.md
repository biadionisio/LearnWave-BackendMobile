# 📚 Assistente de Português — Spring Boot

Conversão completa do app React para **Java 17 + Spring Boot 3 + Thymeleaf**.

## 🗂️ Estrutura do projeto

```
PortuguesSpring/
├── pom.xml
└── src/main/
    ├── java/com/portugues/app/
    │   ├── PortuguesApplication.java       ← @SpringBootApplication
    │   ├── controller/
    │   │   └── MainController.java         ← Todas as rotas (GET/POST)
    │   ├── model/
    │   │   ├── User.java                   ← Entidade usuário
    │   │   ├── Message.java                ← Entidade mensagem
    │   │   └── LoginForm.java              ← DTO do formulário de login
    │   ├── repository/
    │   │   └── UserRepository.java         ← Dados em memória (= USERS do React)
    │   └── service/
    │       ├── AuthService.java            ← Login/logout via HttpSession
    │       └── ChatService.java            ← Mensagens por sessão (@SessionScope)
    └── resources/
        ├── application.properties
        ├── templates/
        │   ├── home.html                   ← HomeScreen
        │   ├── about.html                  ← AboutScreen
        │   ├── role.html                   ← RoleScreen
        │   ├── login.html                  ← LoginScreen
        │   └── chat.html                   ← ChatScreen
        └── static/css/
            └── style.css                   ← Mesma paleta e animações do React
```

## ▶️ Como rodar

### Pré-requisitos
- Java 17+
- Maven 3.8+

### Executar
```bash
cd PortuguesSpring
mvn spring-boot:run
```

Acesse: **http://localhost:8080**

### Testes
```bash
mvn test
```

## 🔑 Logins de demonstração

| Perfil     | Login         | Senha |
|------------|---------------|-------|
| Professor  | prof.ana      | 1234  |
| Professor  | prof.carlos   | 1234  |
| Aluno      | joao.silva    | 1234  |
| Aluno      | maria.souza   | 1234  |
| Aluno      | lucas.dias    | 1234  |

## 🔄 Mapeamento React → Spring Boot

| React                     | Spring Boot                          |
|---------------------------|--------------------------------------|
| `useState("screen")`      | URLs + navegação por rotas           |
| `USERS` (objeto JS)       | `UserRepository` (lista em memória)  |
| `LoginScreen` + estado    | `LoginForm` DTO + `POST /login`      |
| `ChatService` (useState)  | `ChatService` @SessionScope          |
| `setTimeout` simulado     | Resposta automática no mesmo request |
| CSS-in-JS / var()         | `style.css` com as mesmas variáveis  |
| Thymeleaf templates       | HTML com `th:*` substituindo JSX     |
