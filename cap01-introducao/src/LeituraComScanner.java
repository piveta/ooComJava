import java.util.Scanner;
import static java.lang.IO.*;

void main(){
    var s = new Scanner(System.in);
    println("Nome: ");
    var nome = s.nextLine();
    println("Idade: ");
    var idade = s.nextInt();
    s.nextLine(); // Consome a quebra de linha
    println("Localidade: ");
    var endereco = s.nextLine();
    println("Dados informados:");
    println("Nome: " + nome + ", Idade: " + idade);
    println("Localidade: " + endereco);
}
