package com.portugues.app.repository;

import com.portugues.app.model.User;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Repository
public class UserRepository {

    private static final List<User> USERS = Arrays.asList(
        // Professores
        new User("p1", "prof.ana",    "1234", "Profa. Ana Lima",   "👩‍🏫", "professor", null),
        new User("p2", "prof.carlos", "1234", "Prof. Carlos Melo", "👨‍🏫", "professor", null),
        // Alunos
        new User("a1", "joao.silva",  "1234", "João Silva",  "🧒", "aluno", "7º A"),
        new User("a2", "maria.souza", "1234", "Maria Souza", "👧", "aluno", "8º B"),
        new User("a3", "lucas.dias",  "1234", "Lucas Dias",  "🧑", "aluno", "6º C")
    );

    /** Finds a user by role + login + senha. Returns empty if not found. */
    public Optional<User> authenticate(String role, String login, String senha) {
        return USERS.stream()
            .filter(u -> u.getRole().equals(role)
                      && u.getLogin().equals(login.trim())
                      && u.getSenha().equals(senha))
            .findFirst();
    }
}
