# Capítulo 2 · Orientação a objetos

[Site de apoio de Orientação a Objetos com Java](https://oocomjava.com.br/) · [Todos os capítulos](../README.md)

## Exemplos

| Seção ou assunto | Arquivos Java |
| --- | --- |
| Classes, atributos e métodos | [Agencia.java](src/Agencia.java), [AgenciaCliente.java](src/AgenciaCliente.java), [Conta.java](src/Conta.java), [ContaCliente.java](src/ContaCliente.java), [l4/Conta.java](src/l4/Conta.java), [l4/Main.java](src/l4/Main.java) |
| Herança | [ContaCorrente.java](src/ContaCorrente.java), [ContaCorrenteCliente.java](src/ContaCorrenteCliente.java), [ContaPoupança.java](src/ContaPoupan%C3%A7a.java) |
| Polimorfismo | [Figura.java](src/Figura.java), [Liskov.java](src/Liskov.java), [Polimorfismo.java](src/Polimorfismo.java) |
| Interfaces | [IConta.java](src/IConta.java) |
| Exercícios e exemplos complementares | [Exercicio.java](src/Exercicio.java) |

## Como executar

Abra o projeto Maven no IntelliJ com o JDK 25 e execute a classe que contém `main`. Para compilar pelo terminal, na raiz do repositório execute `mvn -pl cap02-orientacao-a-objetos compile`.

Exemplo de execução pelo terminal, na raiz do repositório:

```sh
java -cp cap02-orientacao-a-objetos/target/classes ContaCliente
```
