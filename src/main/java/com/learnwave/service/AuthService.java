package com.learnwave.service;

import com.learnwave.config.JwtUtil;
import com.learnwave.dto.LoginRequest;
import com.learnwave.dto.LoginResponse;
import com.learnwave.model.User;
import com.learnwave.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    public LoginResponse login(LoginRequest req) {
        User user = userRepo.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if (!encoder.matches(req.getPassword(), user.getPassword()))
            throw new RuntimeException("Senha incorreta");

        if (!user.getRole().name().equals(req.getRole()))
            throw new RuntimeException("Perfil incorreto para este usuário");

        String token = jwtUtil.generate(user.getEmail());
        return new LoginResponse(token, user.getId(), user.getName(), user.getRole().name(), user.getAvatar());
    }

    public LoginResponse register(String email, String password, String name, String role, String avatar) {
        if (userRepo.findByEmail(email).isPresent())
            throw new RuntimeException("E-mail já cadastrado");

        User user = new User();
        user.setEmail(email);
        user.setPassword(encoder.encode(password));
        user.setName(name);
        user.setRole(User.Role.valueOf(role));
        user.setAvatar(avatar != null ? avatar : name.substring(0, Math.min(2, name.length())).toUpperCase());
        userRepo.save(user);

        String token = jwtUtil.generate(user.getEmail());
        return new LoginResponse(token, user.getId(), user.getName(), user.getRole().name(), user.getAvatar());
    }
}
