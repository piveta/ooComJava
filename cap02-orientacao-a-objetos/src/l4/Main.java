package l4;

public class Main {
    public static void main() {
        var c = new l4.Conta(); //(*@ \label{oo:l4:atribuicao} @*)
        c.saldo = 100.00;    //(*@ \label{oo:l4:saldo} @*)
        c.sacar(50.00);  //    (*@ \label{oo:l4:sacar} @*)
        c.depositar(100.00);// (*@ \label{oo:l4:depositar} @*)
        IO.println("Saldo: " + c.saldo);// (*@ \label{oo:l4:impressao} @*)
    }
}

