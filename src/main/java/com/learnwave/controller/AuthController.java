package com.learnwave.controller;

import com.learnwave.dto.LoginRequest;
import com.learnwave.dto.LoginResponse;
import com.learnwave.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest req) {
        return ResponseEntity.ok(authService.login(req));
    }

    @PostMapping("/register")
    public ResponseEntity<LoginResponse> register(@RequestBody Map<String, String> body) {
        return ResponseEntity.ok(authService.register(
                body.get("email"), body.get("password"),
                body.get("name"), body.get("role"), body.get("avatar")
        ));
    }
}
