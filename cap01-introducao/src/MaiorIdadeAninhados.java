void main() {
    var idade = Integer.parseInt(IO.readln("Idade: "));
    if (idade >= 18) {
        IO.println("Maior de idade");
        IO.println("Acesso permitido");
        if (idade >= 65)
            IO.println("Acesso prioritário concedido");
    } else {
        IO.println("Menor de idade");
        IO.println("Acesso negado");
    }
}
