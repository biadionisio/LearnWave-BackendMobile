package com.learnwave.repository;

import com.learnwave.model.Conversation;
import com.learnwave.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ConversationRepository extends JpaRepository<Conversation, Long> {
    List<Conversation> findByProfessor(User professor);
    List<Conversation> findByAluno(User aluno);
    Optional<Conversation> findByProfessorAndAluno(User professor, User aluno);
}
