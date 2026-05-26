package com.portugues.app.service;

import com.portugues.app.model.Message;
import com.portugues.app.model.Message.From;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
@SessionScope
public class ChatService {

    private final List<Message> messages = new ArrayList<>();
    private final AtomicLong idSeq = new AtomicLong(1);

    public ChatService() {
        // Initial system message — mirrors INITIAL_MSGS in React
        messages.add(new Message(idSeq.getAndIncrement(), From.SYSTEM,
            "Conversa iniciada! Bom estudo 📖"));
    }

    public List<Message> getMessages() {
        return messages;
    }

    /**
     * Appends a user message and a simulated auto-reply.
     * Returns the auto-reply so the controller can pass it to the view.
     */
    public void sendMessage(String text, String role) {
        if (text == null || text.isBlank()) return;

        messages.add(new Message(idSeq.getAndIncrement(), From.ME, text.trim()));

        String reply = "aluno".equals(role)
            ? "Olá! Recebi sua mensagem. Responderei em breve 😊"
            : "Olá! Sua dúvida foi registrada. Em breve responderei! ✏️";

        messages.add(new Message(idSeq.getAndIncrement(), From.OTHER, reply));
    }

    public void clear() {
        messages.clear();
    }
}
