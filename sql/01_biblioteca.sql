-- Tabela que armazena os itens da biblioteca.
CREATE TABLE item (
                      id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                      codigo INTEGER NOT NULL,
                      titulo VARCHAR(200) NOT NULL,
                      tipo VARCHAR(20) NOT NULL,
                      autor VARCHAR(150),
                      edicao VARCHAR(50),
                      disponivel BOOLEAN NOT NULL DEFAULT TRUE,

    -- Permite apenas os tipos definidos.
                      CONSTRAINT chk_item_tipo
                          CHECK (tipo IN ('LIVRO', 'REVISTA'))
);

-- Tabela que armazena os usuários da biblioteca.
CREATE TABLE usuario (
                         id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                         nome VARCHAR(150) NOT NULL,
                         tipo VARCHAR(20) NOT NULL,
                         limite_itens INTEGER NOT NULL,

    -- Permite apenas os tipos definidos.
                         CONSTRAINT chk_usuario_tipo
                             CHECK (tipo IN ('ALUNO', 'PROFESSOR')),

    -- Impede limite de empréstimos negativo.
                         CONSTRAINT chk_usuario_limite
                             CHECK (limite_itens >= 0)
);

-- Tabela que registra os empréstimos.
CREATE TABLE emprestimo (
                            id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

    -- Relaciona o empréstimo ao item.
                            item_id INTEGER NOT NULL,

    -- Relaciona o empréstimo ao usuário.
                            usuario_id INTEGER NOT NULL,

                            data_retirada DATE NOT NULL,
                            data_devolucao_prevista DATE NOT NULL,

    -- Fica vazio enquanto o item não for devolvido.
                            data_devolucao DATE,

                            valor_multa NUMERIC(10, 2) NOT NULL DEFAULT 0.00,

    -- Chaves estrangeiras.
                            CONSTRAINT fk_emprestimo_item
                                FOREIGN KEY (item_id)
                                    REFERENCES item(id),

                            CONSTRAINT fk_emprestimo_usuario
                                FOREIGN KEY (usuario_id)
                                    REFERENCES usuario(id)
);
-- Insere os itens de teste.
INSERT INTO item (codigo, titulo, tipo, autor, edicao, disponivel)
VALUES
    (1, 'Java para Iniciantes', 'LIVRO', 'Herbert Schildt', NULL, FALSE),
    (2, 'POO com Java', 'LIVRO', 'Deitel', NULL, TRUE),
    (3, 'Revista Tecnologia', 'REVISTA', NULL, 'Edicao 10', TRUE),
    (4, 'Revista Programacao', 'REVISTA', NULL, 'Edicao 15', TRUE);

-- Insere os usuários de teste.
INSERT INTO usuario (nome, tipo, limite_itens)
VALUES
    ('Gilmar', 'ALUNO', 3),
    ('Jaques', 'PROFESSOR', 5);


-- Insere os empréstimos de teste.
INSERT INTO emprestimo (
    item_id,
    usuario_id,
    data_retirada,
    data_devolucao_prevista,
    data_devolucao,
    valor_multa
)
VALUES
    -- Empréstimo em aberto.
    (1, 1, '2026-08-18', '2026-09-01', NULL, 0.00),

    -- Empréstimo já devolvido.
    (2, 2, '2026-08-01', '2026-08-08', '2026-08-10', 1.00);