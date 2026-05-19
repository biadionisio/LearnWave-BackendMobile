package com.learnwave.controller;

import com.learnwave.dto.MessageRequest;
import com.learnwave.model.Message;
import com.learnwave.model.User;
import com.learnwave.service.ChatService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/conversations/{conversationId}/messages")
@RequiredArgsConstructor
public class MessageController {

    private final ChatService chatService;

    @GetMapping
    public ResponseEntity<List<Message>> list(@PathVariable Long conversationId) {
        return ResponseEntity.ok(chatService.getMessages(conversationId));
    }

    @PostMapping
    public ResponseEntity<Message> send(@PathVariable Long conversationId,
                                        @AuthenticationPrincipal User user,
                                        @Valid @RequestBody MessageRequest req) {
        return ResponseEntity.ok(chatService.sendMessage(conversationId, user, req.getText()));
    }
}
