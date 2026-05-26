package com.learnwave.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String senha;

    @Column(name = "tipo_usuario", nullable = false)
    @Enumerated(EnumType.STRING)
    private Role tipoUsuario;

    private String cpf;
    private String telefone;
    private String escola;

    @Column(name = "documento_url")
    private String documentoUrl;

    @Column(name = "status_verificacao")
    private String statusVerificacao;

    @Column(name = "area_ensino")
    private String areaEnsino;

    private String formacao;
    private String experiencia;
    private String status;
    private String bio;

    @Column(name = "fotoPerfil")
    private String fotoPerfil;

    @Column(name = "data_criacao")
    private LocalDateTime dataCriacao;

    @Column(name = "data_atualizacao")
    private LocalDateTime dataAtualizacao;

    public enum Role {
        ALUNO, PROFESSOR, ADMIN
    }

    // compatibilidade com código existente que usa .getName() e .getPassword()
    public String getName()     { return nome; }
    public String getPassword() { return senha; }
    public Role   getRole()     { return tipoUsuario; }
}
