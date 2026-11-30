package jdbc2Heranca;

import static java.lang.IO.println;

public class DBExemplo {
    public static void main(String[] args) {
        var dao = new AlunoDAO();
        println("Apagando todos os alunos...");
        for (var aluno : dao.buscarTodos())
            dao.excluir(aluno);
        println("Inserindo alunos...");
        dao.inserir(new Aluno(1, "Maria"));
        dao.inserir(new Aluno(2, "Pedro"));
        dao.inserir(new Aluno(3, "Joao"));
        listar("Listando os alunos...", dao.buscarTodos());
        println("Alterando um aluno...");
        dao.alterar(new Aluno(1, "Maria da Silva"));
        listar("Listando os alunos...", dao.buscarTodos());
    }
    // Método auxiliar - listar
    private static void listar(String s, Iterable<?> i) {
        println(s);
        i.forEach(System.out::println);
    }
}
