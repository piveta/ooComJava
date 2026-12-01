-- Execute em uma base academico vazia.
CREATE TABLE aluno (
    matricula integer PRIMARY KEY,
    nome varchar(100) NOT NULL
);

-- Tabela usada pela versão jdbc2Heranca do capítulo 6.
CREATE TABLE alunos (
    matricula integer PRIMARY KEY,
    nome varchar(100) NOT NULL
);
