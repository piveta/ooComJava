# Capítulo 3 · Usando classes: acesso a dados

[Site de apoio de Orientação a Objetos com Java](https://oocomjava.com.br/) · [Todos os capítulos](../README.md)

## Exemplos

| Seção ou assunto | Arquivos Java |
| --- | --- |
| Conexão, inserção, consulta, alteração e exclusão com JDBC | [DBExemplo.java](src/DBExemplo.java) |

## Como executar

Abra o projeto Maven no IntelliJ com o JDK 25 e execute a classe que contém `main`. Para compilar pelo terminal, na raiz do repositório execute `mvn -pl cap03-acesso-a-dados compile`.

Para os exemplos JDBC, siga a [preparação do PostgreSQL](../README.md#exemplos-com-postgresql). No IntelliJ, use a configuração Maven para incluir o driver pgJDBC no classpath.

Execute `DBExemplo`. O exemplo opera sobre a tabela `aluno` e insere matrículas fixas. Use uma base didática recém-preparada para repetir a execução.
