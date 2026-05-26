package com.portugues.app.model;

public class User {

    private String id;
    private String login;
    private String senha;
    private String nome;
    private String avatar;
    private String role;   // "professor" | "aluno"
    private String turma;  // only for aluno

    public User() {}

    public User(String id, String login, String senha,
                String nome, String avatar, String role, String turma) {
        this.id     = id;
        this.login  = login;
        this.senha  = senha;
        this.nome   = nome;
        this.avatar = avatar;
        this.role   = role;
        this.turma  = turma;
    }

    // ── Getters & Setters ─────────────────────────────────────────────────────

    public String getId()     { return id; }
    public void setId(String id) { this.id = id; }

    public String getLogin()  { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getSenha()  { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public String getNome()   { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getAvatar() { return avatar; }
    public void setAvatar(String avatar) { this.avatar = avatar; }

    public String getRole()   { return role; }
    public void setRole(String role) { this.role = role; }

    public String getTurma()  { return turma; }
    public void setTurma(String turma) { this.turma = turma; }
}
