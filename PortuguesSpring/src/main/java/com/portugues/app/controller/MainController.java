package com.portugues.app.controller;

import com.portugues.app.model.LoginForm;
import com.portugues.app.model.User;
import com.portugues.app.service.AuthService;
import com.portugues.app.service.ChatService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
public class MainController {

    private final AuthService authService;
    private final ChatService chatService;

    public MainController(AuthService authService, ChatService chatService) {
        this.authService = authService;
        this.chatService = chatService;
    }

    // ── Home ─────────────────────────────────────────────────────────────────

    @GetMapping("/")
    public String home() {
        return "home";
    }

    // ── Sobre ────────────────────────────────────────────────────────────────

    @GetMapping("/sobre")
    public String sobre() {
        return "about";
    }

    // ── Escolha de perfil ─────────────────────────────────────────────────────

    @GetMapping("/perfil")
    public String perfil() {
        return "role";
    }

    // ── Login ─────────────────────────────────────────────────────────────────

    @GetMapping("/login")
    public String loginPage(@RequestParam(defaultValue = "aluno") String role, Model model) {
        model.addAttribute("role", role);
        model.addAttribute("loginForm", new LoginForm());
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@ModelAttribute LoginForm form,
                          HttpSession session,
                          RedirectAttributes redirect) {
        Optional<User> user = authService.login(form.getRole(), form.getLogin(), form.getSenha(), session);
        if (user.isPresent()) {
            return "redirect:/chat";
        }
        redirect.addFlashAttribute("erro", "Login ou senha incorretos. Tente novamente.");
        redirect.addFlashAttribute("role", form.getRole());
        return "redirect:/login?role=" + form.getRole();
    }

    // ── Chat ──────────────────────────────────────────────────────────────────

    @GetMapping("/chat")
    public String chat(HttpSession session, Model model) {
        if (!authService.isLoggedIn(session)) return "redirect:/";
        User user = authService.getCurrentUser(session);
        model.addAttribute("user", user);
        model.addAttribute("messages", chatService.getMessages());
        return "chat";
    }

    @PostMapping("/chat/send")
    public String sendMessage(@RequestParam String text, HttpSession session) {
        if (!authService.isLoggedIn(session)) return "redirect:/";
        User user = authService.getCurrentUser(session);
        chatService.sendMessage(text, user.getRole());
        return "redirect:/chat";
    }

    // ── Logout ────────────────────────────────────────────────────────────────

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        chatService.clear();
        authService.logout(session);
        return "redirect:/";
    }
}
