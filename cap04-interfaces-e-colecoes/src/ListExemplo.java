void main(String[] args) {
    // Criando a lista original
    List<Aluno> alunos = new ArrayList<>();
    alunos.add(new Aluno("Alex", 1));
    alunos.add(new Aluno("Bianca", 2));
    alunos.add(new Aluno("Juliana", 3));
    imprimir("Lista original", alunos);

    // Adicionando um aluno na posição 1
    alunos.add(1, new Aluno("Carla", 4));
    imprimir("Lista após adição", alunos);

    // Obtendo o aluno na posição 1
    IO.println("\nAcessando o aluno na posição 1: " + alunos.get(1));

    // Substituindo o aluno da posição 2
    IO.println("\nAlterando o aluno da posição 2:");
    Aluno anterior = alunos.set(2, new Aluno("Daniel", 5));
    IO.println("\tAnterior: " + anterior);
    IO.println("\tAtual: " + alunos.get(2));
    imprimir("Lista após alteração", alunos);

    // Removendo o aluno da posição 0
    IO.println("\nAluno removido: " + alunos.remove(0));
    imprimir("Lista final", alunos);

}

public static void imprimir(String msg, Iterable<?> iteravel) {
    IO.println("\n"+msg+":\n"+"-".repeat(20));
    iteravel.forEach(IO::println);
}

