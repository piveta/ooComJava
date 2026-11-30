void main() {
    var idade = Integer.parseInt(IO.readln("Idade: "));
    if (idade >= 18){
        IO.println("Maior de idade");
        IO.println("Acesso permitido");
    }
    else {
        IO.println("Menor de idade");
        IO.println("Acesso negado");
    }
}
