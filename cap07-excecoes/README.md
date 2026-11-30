# Capítulo 7 · Tratamento de exceções

[Site de apoio de Orientação a Objetos com Java](https://oocomjava.com.br/) · [Todos os capítulos](../README.md)

## Exemplos

| Seção ou assunto | Arquivos Java |
| --- | --- |
| Capturando e tratando exceções | [DBExemplo.java](src/DBExemplo.java), [l4/DBExemplo.java](src/l4/DBExemplo.java), [l5/DBExemplo.java](src/l5/DBExemplo.java), [l6/DBExemplo.java](src/l6/DBExemplo.java) |
| Bloco finally | [l7/DBExemplo.java](src/l7/DBExemplo.java), [l8/DBExemplo.java](src/l8/DBExemplo.java), [l9/DBExemplo.java](src/l9/DBExemplo.java) |
| Usando try com recursos | [l12/DBExemplo.java](src/l12/DBExemplo.java) |
| Especificando exceções com throws | [l16/Processar.java](src/l16/Processar.java), [l17/ExemploExcecaoGenerica.java](src/l17/ExemploExcecaoGenerica.java), [l19/DBExemplo.java](src/l19/DBExemplo.java) |
| Criando e lançando exceções | [l20/LimiteUnitarioExcedidoException.java](src/l20/LimiteUnitarioExcedidoException.java), [l21/Conta.java](src/l21/Conta.java) |

## Como executar

Abra o projeto Maven no IntelliJ com o JDK 25 e execute a classe que contém `main`. Para compilar pelo terminal, na raiz do repositório execute `mvn -pl cap07-excecoes compile`.

Para os exemplos JDBC, siga a [preparação do PostgreSQL](../README.md#exemplos-com-postgresql). No IntelliJ, use a configuração Maven para incluir o driver pgJDBC no classpath.

Os exemplos `l4`, `l6` e `l7` a `l9` fazem consultas a nomes de tabela inexistentes (`aluo` ou `alno`) para exercitar caminhos de exceção. Para executar um exemplo sem banco, use `l17.ExemploExcecaoGenerica`.
