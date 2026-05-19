-- =============================================================
--  LearnWave — Script SQL Server
-- =============================================================

-- -------------------------------------------------------------
--  Criação do banco
-- -------------------------------------------------------------
CREATE DATABASE learnwave;
GO

USE learnwave;
GO

-- -------------------------------------------------------------
--  DDL — Tabelas
-- -------------------------------------------------------------

CREATE TABLE users (
    id       BIGINT        NOT NULL IDENTITY(1,1),
    email    NVARCHAR(255) NOT NULL,
    password NVARCHAR(255) NOT NULL,
    name     NVARCHAR(255) NOT NULL,
    role     NVARCHAR(20)  NOT NULL,
    avatar   NVARCHAR(10)  NULL,
    CONSTRAINT PK_users        PRIMARY KEY (id),
    CONSTRAINT UQ_users_email  UNIQUE      (email),
    CONSTRAINT CK_users_role   CHECK       (role IN ('professor', 'aluno'))
);
GO

CREATE TABLE conversation (
    id           BIGINT NOT NULL IDENTITY(1,1),
    professor_id BIGINT NOT NULL,
    aluno_id     BIGINT NOT NULL,
    CONSTRAINT PK_conversation     PRIMARY KEY (id),
    CONSTRAINT UQ_conversation     UNIQUE      (professor_id, aluno_id),
    CONSTRAINT FK_conv_professor   FOREIGN KEY (professor_id) REFERENCES users (id),
    CONSTRAINT FK_conv_aluno       FOREIGN KEY (aluno_id)     REFERENCES users (id)
);
GO

CREATE TABLE message (
    id              BIGINT         NOT NULL IDENTITY(1,1),
    conversation_id BIGINT         NOT NULL,
    sender_id       BIGINT         NOT NULL,
    text            NVARCHAR(MAX)  NOT NULL,
    sent_at         DATETIME2      NOT NULL DEFAULT SYSDATETIME(),
    CONSTRAINT PK_message          PRIMARY KEY (id),
    CONSTRAINT FK_msg_conversation FOREIGN KEY (conversation_id) REFERENCES conversation (id) ON DELETE CASCADE,
    CONSTRAINT FK_msg_sender       FOREIGN KEY (sender_id)       REFERENCES users (id)
);
GO

-- -------------------------------------------------------------
--  DML — Dados de exemplo (espelho do DataSeeder.java)
--  Senha de todos os usuários: 123456
-- -------------------------------------------------------------

INSERT INTO users (email, password, name, role, avatar) VALUES
    ('carlos@learnwave.com', '$2a$10$Xl9b1QwErTyUiOpAsDfGhJkLzXcVbNmQwErTyUiOpAsDfGhJkLzXc', 'Prof. Carlos Silva', 'professor', 'CS'),
    ('ana@learnwave.com',    '$2a$10$Xl9b1QwErTyUiOpAsDfGhJkLzXcVbNmQwErTyUiOpAsDfGhJkLzXc', 'Prof. Ana Souza',    'professor', 'AS'),
    ('joao@learnwave.com',   '$2a$10$Xl9b1QwErTyUiOpAsDfGhJkLzXcVbNmQwErTyUiOpAsDfGhJkLzXc', 'João Aluno',         'aluno',     'JA'),
    ('maria@learnwave.com',  '$2a$10$Xl9b1QwErTyUiOpAsDfGhJkLzXcVbNmQwErTyUiOpAsDfGhJkLzXc', 'Maria Aluna',        'aluno',     'MA');
GO

-- Conversas
INSERT INTO conversation (professor_id, aluno_id) VALUES
    (1, 3),  -- Carlos <-> João
    (2, 3),  -- Ana    <-> João
    (1, 4);  -- Carlos <-> Maria
GO

-- Mensagens — conversa 1 (Carlos <-> João)
INSERT INTO message (conversation_id, sender_id, text, sent_at) VALUES
    (1, 1, 'Olá turma! Tudo bem?',          '2025-01-01 09:00:00'),
    (1, 3, 'Tudo sim, professor!',           '2025-01-01 09:05:00'),
    (1, 1, 'Não esqueçam da prova amanhã!', '2025-01-01 09:10:00');

-- Mensagens — conversa 2 (Ana <-> João)
INSERT INTO message (conversation_id, sender_id, text, sent_at) VALUES
    (2, 2, 'Bom dia! Enviei o material no grupo.', '2025-01-01 08:30:00'),
    (2, 3, 'Obrigado, professora!',                '2025-01-01 08:45:00');

-- Mensagens — conversa 3 (Carlos <-> Maria)
INSERT INTO message (conversation_id, sender_id, text, sent_at) VALUES
    (3, 4, 'Professora, quando é a entrega do trabalho?', '2025-01-01 10:00:00'),
    (3, 1, 'Na sexta-feira até as 18h.',                  '2025-01-01 10:15:00'),
    (3, 4, 'Entendi, obrigada!',                          '2025-01-01 10:16:00');
GO
