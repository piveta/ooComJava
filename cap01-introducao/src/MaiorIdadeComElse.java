void main() {
    var idade = Integer.parseInt(IO.readln("Idade: "));
    if (idade >= 18)
        IO.println("Maior de idade");
    else
        IO.println("Menor de idade");
}