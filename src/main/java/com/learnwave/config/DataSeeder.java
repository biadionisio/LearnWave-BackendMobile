package com.learnwave.config;

import com.learnwave.model.Conversation;
import com.learnwave.model.Message;
import com.learnwave.model.User;
import com.learnwave.repository.ConversationRepository;
import com.learnwave.repository.MessageRepository;
import com.learnwave.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepo;
    private final ConversationRepository convRepo;
    private final MessageRepository msgRepo;
    private final PasswordEncoder encoder;

    @Override
    public void run(String... args) {
        User carlos = createUser("carlos@learnwave.com", "123456", "Prof. Carlos Silva", User.Role.professor, "CS");
        User ana    = createUser("ana@learnwave.com",    "123456", "Prof. Ana Souza",    User.Role.professor, "AS");
        User joao   = createUser("joao@learnwave.com",  "123456", "João Aluno",         User.Role.aluno,     "JA");
        User maria  = createUser("maria@learnwave.com", "123456", "Maria Aluna",        User.Role.aluno,     "MA");

        Conversation c1 = createConversation(carlos, joao);
        addMessage(c1, carlos, "Olá turma! Tudo bem?");
        addMessage(c1, joao,   "Tudo sim, professor!");
        addMessage(c1, carlos, "Não esqueçam da prova amanhã!");

        Conversation c2 = createConversation(ana, joao);
        addMessage(c2, ana,  "Bom dia! Enviei o material no grupo.");
        addMessage(c2, joao, "Obrigado, professora!");

        Conversation c3 = createConversation(carlos, maria);
        addMessage(c3, maria,  "Professora, quando é a entrega do trabalho?");
        addMessage(c3, carlos, "Na sexta-feira até as 18h.");
        addMessage(c3, maria,  "Entendi, obrigada!");
    }

    private User createUser(String email, String pass, String name, User.Role role, String avatar) {
        User u = new User();
        u.setEmail(email);
        u.setPassword(encoder.encode(pass));
        u.setName(name);
        u.setRole(role);
        u.setAvatar(avatar);
        return userRepo.save(u);
    }

    private Conversation createConversation(User professor, User aluno) {
        Conversation c = new Conversation();
        c.setProfessor(professor);
        c.setAluno(aluno);
        return convRepo.save(c);
    }

    private void addMessage(Conversation conv, User sender, String text) {
        Message m = new Message();
        m.setConversation(conv);
        m.setSender(sender);
        m.setText(text);
        msgRepo.save(m);
    }
}
