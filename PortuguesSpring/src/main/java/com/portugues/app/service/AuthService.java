package com.portugues.app.service;

import com.portugues.app.model.User;
import com.portugues.app.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<User> login(String role, String login, String senha, HttpSession session) {
        Optional<User> user = userRepository.authenticate(role, login, senha);
        user.ifPresent(u -> session.setAttribute("loggedUser", u));
        return user;
    }

    public void logout(HttpSession session) {
        session.invalidate();
    }

    public User getCurrentUser(HttpSession session) {
        return (User) session.getAttribute("loggedUser");
    }

    public boolean isLoggedIn(HttpSession session) {
        return getCurrentUser(session) != null;
    }
}
