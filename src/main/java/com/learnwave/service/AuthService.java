package com.learnwave.service;

import com.learnwave.config.JwtUtil;
import com.learnwave.dto.LoginRequest;
import com.learnwave.dto.LoginResponse;
import com.learnwave.model.User;
import com.learnwave.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    public LoginResponse login(LoginRequest req) {
        User user = userRepo.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if (!encoder.matches(req.getPassword(), user.getSenha()))
            throw new RuntimeException("Senha incorreta");

        if (!user.getTipoUsuario().name().equalsIgnoreCase(req.getRole()))
            throw new RuntimeException("Perfil incorreto para este usuário");

        String token = jwtUtil.generate(user.getEmail());
        return new LoginResponse(token, user.getId(), user.getNome(), user.getTipoUsuario().name(), user.getFotoPerfil());
    }

    public LoginResponse register(String email, String password, String name, String role, String avatar) {
        if (userRepo.findByEmail(email).isPresent())
            throw new RuntimeException("E-mail já cadastrado");

        User user = new User();
        user.setEmail(email);
        user.setSenha(encoder.encode(password));
        user.setNome(name);
        user.setTipoUsuario(User.Role.valueOf(role.toUpperCase()));
        user.setFotoPerfil(avatar);
        user.setStatus("ativo");
        user.setStatusVerificacao("PENDENTE");
        user.setDataCriacao(LocalDateTime.now());
        userRepo.save(user);

        String token = jwtUtil.generate(user.getEmail());
        return new LoginResponse(token, user.getId(), user.getNome(), user.getTipoUsuario().name(), user.getFotoPerfil());
    }
}
