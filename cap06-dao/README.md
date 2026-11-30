# Capítulo 6 · Estendendo classes: acesso a dados

[Site de apoio de Orientação a Objetos com Java](https://oocomjava.com.br/) · [Todos os capítulos](../README.md)

## Exemplos

| Seção ou assunto | Arquivos Java |
| --- | --- |
| Criando um DAO | [jdbc1/Aluno.java](src/jdbc1/Aluno.java), [jdbc1/AlunoDAO.java](src/jdbc1/AlunoDAO.java), [jdbc1/DadosConexao.java](src/jdbc1/DadosConexao.java), [jdbc1/DBExemplo.java](src/jdbc1/DBExemplo.java) |
| Criando um DAO genérico | [jdbc2Heranca/AbstractDAO.java](src/jdbc2Heranca/AbstractDAO.java), [jdbc2Heranca/Aluno.java](src/jdbc2Heranca/Aluno.java), [jdbc2Heranca/AlunoDAO.java](src/jdbc2Heranca/AlunoDAO.java), [jdbc2Heranca/DadosConexao.java](src/jdbc2Heranca/DadosConexao.java), [jdbc2Heranca/DBExemplo.java](src/jdbc2Heranca/DBExemplo.java) |

## Como executar

Abra o projeto Maven no IntelliJ com o JDK 25 e execute a classe que contém `main`. Para compilar pelo terminal, na raiz do repositório execute `mvn -pl cap06-dao compile`.

Para os exemplos JDBC, siga a [preparação do PostgreSQL](../README.md#exemplos-com-postgresql). No IntelliJ, use a configuração Maven para incluir o driver pgJDBC no classpath.

Execute `jdbc1.DBExemplo` ou `jdbc2Heranca.DBExemplo`. A primeira versão usa a tabela `aluno` e a segunda usa `alunos`. As duas apagam os registros da tabela antes de inserir os dados de demonstração.
