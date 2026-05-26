package com.learnwave.service;

import com.learnwave.model.Conversation;
import com.learnwave.model.Message;
import com.learnwave.model.User;
import com.learnwave.repository.ConversationRepository;
import com.learnwave.repository.MessageRepository;
import com.learnwave.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final ConversationRepository convRepo;
    private final MessageRepository msgRepo;
    private final UserRepository userRepo;

    public List<Conversation> getConversations(User user) {
        if (user.getTipoUsuario() == User.Role.PROFESSOR)
            return convRepo.findByProfessor(user);
        return convRepo.findByAluno(user);
    }

    public Conversation getOrCreate(Long professorId, Long alunoId) {
        User professor = userRepo.findById(professorId).orElseThrow();
        User aluno = userRepo.findById(alunoId).orElseThrow();
        return convRepo.findByProfessorAndAluno(professor, aluno)
                .orElseGet(() -> {
                    Conversation c = new Conversation();
                    c.setProfessor(professor);
                    c.setAluno(aluno);
                    return convRepo.save(c);
                });
    }

    public List<Message> getMessages(Long conversationId) {
        return msgRepo.findByConversationIdOrderBySentAtAsc(conversationId);
    }

    public Message sendMessage(Long conversationId, User sender, String text) {
        Conversation conv = convRepo.findById(conversationId).orElseThrow();
        Message msg = new Message();
        msg.setConversation(conv);
        msg.setSender(sender);
        msg.setText(text);
        return msgRepo.save(msg);
    }

    public List<User> listByRole(User.Role role) {
        return userRepo.findByTipoUsuario(role);
    }
}
