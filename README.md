# Orientação a Objetos com Java

Exemplos Java de **Orientação a Objetos com Java**, 1ª edição (2025), de **Eduardo Kessler Piveta**. Os índices de cada capítulo ligam as seções do livro aos arquivos completos.

[Site de apoio de Orientação a Objetos com Java](https://oocomjava.com.br/) · [Livro na Amazon](https://www.amazon.com.br/dp/B0FWZ6HYVP)

<img width="348" height="522" alt="Capa do livro Orientação a Objetos com Java" src="https://github.com/user-attachments/assets/364971cf-5077-4538-93e3-ec28ab19bd24" />

## Capítulos

1. [Introdução](cap01-introducao/README.md)
2. [Orientação a objetos](cap02-orientacao-a-objetos/README.md)
3. [Usando classes: acesso a dados](cap03-acesso-a-dados/README.md)
4. [Interfaces e a API de coleções](cap04-interfaces-e-colecoes/README.md)
5. [Tipos genéricos](cap05-tipos-genericos/README.md)
6. [Estendendo classes: acesso a dados](cap06-dao/README.md)
7. [Tratamento de exceções](cap07-excecoes/README.md)

## Compilar e executar

Use o **JDK 25** e o **Maven 3.9 ou posterior**. No IntelliJ IDEA, abra o `pom.xml` da raiz como projeto Maven, selecione o JDK 25 e execute a classe com `main` indicada no capítulo. Pelo terminal, compile todos os capítulos na raiz do repositório:

```sh
mvn clean compile
```

Os arquivos deste repositório são exemplos completos. Quando o livro mostra apenas um trecho, o arquivo pode trazer imports, um `main`, classes auxiliares ou adaptações para execução. Os índices também indicam exemplos de falhas intencionais.

## Exemplos com PostgreSQL

Os capítulos 3, 6 e 7 declaram o driver pgJDBC no Maven. Os exemplos esperam um PostgreSQL local na porta **5434**, com a base `academico` e o usuário e a senha didáticos `postgres`. Use uma instância de teste dedicada. Alguns programas alteram ou apagam registros.

Crie uma base vazia chamada `academico`, conecte-se a ela e execute [o script de preparação](cap03-acesso-a-dados/postgresql.sql). Com o cliente `psql`, a partir da raiz do repositório:

```sh
createdb -h localhost -p 5434 -U postgres academico
psql -h localhost -p 5434 -U postgres -d academico -f cap03-acesso-a-dados/postgresql.sql
```

## Licença

Os exemplos de código deste repositório são distribuídos sob a [licença MIT](LICENSE). O texto e a capa do livro têm seus próprios direitos autorais.

## Sobre o autor

[Site institucional de Eduardo Kessler Piveta](https://www-usr.inf.ufsm.br/~piveta/) · [Página do autor na Amazon](https://amazon.com/author/piveta)
