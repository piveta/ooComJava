import static java.lang.IO.*;

void main(){
    var nome = readln("Nome: ");
    var idade = Integer.parseInt(readln("Idade: "));
    var endereco = readln("Localidade: ");
    println("Dados informados:");
    println("Nome: " + nome + ", Idade: " + idade);
    println("Localidade: " + endereco);
}
