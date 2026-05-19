package com.learnwave.controller;

import com.learnwave.model.User;
import com.learnwave.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final ChatService chatService;

    @GetMapping("/professores")
    public ResponseEntity<List<User>> professores() {
        return ResponseEntity.ok(chatService.listByRole(User.Role.professor));
    }

    @GetMapping("/alunos")
    public ResponseEntity<List<User>> alunos() {
        return ResponseEntity.ok(chatService.listByRole(User.Role.aluno));
    }

    @PutMapping("/perfil")
    public ResponseEntity<User> updatePerfil(@AuthenticationPrincipal User user,
                                              @RequestBody Map<String, String> body) {
        if (body.containsKey("name")) user.setName(body.get("name"));
        if (body.containsKey("avatar")) user.setAvatar(body.get("avatar"));
        return ResponseEntity.ok(user);
    }
}
