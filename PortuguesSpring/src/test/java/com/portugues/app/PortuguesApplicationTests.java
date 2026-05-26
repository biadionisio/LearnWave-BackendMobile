package com.portugues.app;

import com.portugues.app.model.User;
import com.portugues.app.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class PortuguesApplicationTests {

    @Autowired
    UserRepository userRepository;

    @Test
    void contextLoads() {}

    @Test
    void autenticacaoCorreta() {
        Optional<User> user = userRepository.authenticate("aluno", "joao.silva", "1234");
        assertThat(user).isPresent();
        assertThat(user.get().getNome()).isEqualTo("João Silva");
    }

    @Test
    void autenticacaoErrada() {
        Optional<User> user = userRepository.authenticate("aluno", "joao.silva", "errado");
        assertThat(user).isEmpty();
    }

    @Test
    void autenticacaoProfessor() {
        Optional<User> user = userRepository.authenticate("professor", "prof.ana", "1234");
        assertThat(user).isPresent();
        assertThat(user.get().getRole()).isEqualTo("professor");
    }
}
