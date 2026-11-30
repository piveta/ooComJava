void main() {
    // Cria uma lista de nomes de pessoas
    var pessoas = new ArrayList<String>();
    pessoas.add("Maria");
    pessoas.add("Pedro");
    pessoas.add("Paulo");
    // Itera sobre a colecao, mostrando os nomes
    for (var p : pessoas)
        IO.println("Nome da pessoa: " + p);
}
