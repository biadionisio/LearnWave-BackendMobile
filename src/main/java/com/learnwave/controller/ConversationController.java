package com.learnwave.controller;

import com.learnwave.model.Conversation;
import com.learnwave.model.User;
import com.learnwave.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/conversations")
@RequiredArgsConstructor
public class ConversationController {

    private final ChatService chatService;

    @GetMapping
    public ResponseEntity<List<Conversation>> list(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(chatService.getConversations(user));
    }

    @PostMapping
    public ResponseEntity<Conversation> getOrCreate(@RequestBody Map<String, Long> body) {
        return ResponseEntity.ok(chatService.getOrCreate(body.get("professorId"), body.get("alunoId")));
    }
}
