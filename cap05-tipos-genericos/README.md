# Capítulo 5 · Tipos genéricos

[Site de apoio de Orientação a Objetos com Java](https://oocomjava.com.br/) · [Todos os capítulos](../README.md)

## Exemplos

| Seção ou assunto | Arquivos Java |
| --- | --- |
| Classes genéricas e métodos genéricos | [Adaptador.java](src/Adaptador.java), [Adaptador1.java](src/Adaptador1.java), [Imprimir.java](src/Imprimir.java), [Imprimir2.java](src/Imprimir2.java), [Main.java](src/Main.java), [Primeiro.java](src/Primeiro.java), [Primeiro2.java](src/Primeiro2.java) |
| Parâmetros limitados e coringas | [CoringaLimiteInferior.java](src/CoringaLimiteInferior.java), [CoringaLimiteInferiorComErro.java](src/CoringaLimiteInferiorComErro.java), [CoringaLimiteSuperior.java](src/CoringaLimiteSuperior.java), [CoringaLimiteSuperiorComErro.java](src/CoringaLimiteSuperiorComErro.java), [Coringas.java](src/Coringas.java), [CoringasComErro.java](src/CoringasComErro.java), [Multiplicar.java](src/Multiplicar.java), [MultiplosLimites.java](src/MultiplosLimites.java) |
| Herança e subtipos | [Veiculos.java](src/Veiculos.java) |
| Apagamento de tipos e tipos crus | [RawTypes.java](src/RawTypes.java) |
| Exercícios | [Exercicio5.java](src/Exercicio5.java), [Exercicio7.java](src/Exercicio7.java) |

## Como executar

Abra o projeto Maven no IntelliJ com o JDK 25 e execute a classe que contém `main`. Para compilar pelo terminal, na raiz do repositório execute `mvn -pl cap05-tipos-genericos compile`.

Exemplo de execução pelo terminal, na raiz do repositório:

```sh
java -cp cap05-tipos-genericos/target/classes Primeiro
```

Os arquivos de coringas terminados em `ComErro` trazem linhas comentadas que demonstram erros de compilação. Descomente uma linha por vez para reproduzir o diagnóstico. `RawTypes.java` demonstra operações com tipos crus e pode gerar avisos de compilação.
