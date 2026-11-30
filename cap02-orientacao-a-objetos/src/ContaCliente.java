
// void main() {
//    var c = new Conta();
//    c.saldo = 100.00;
//    c.sacar(50.00);
//    c.depositar(100.00);
//    IO.println("Saldo: " + c.saldo);
//}

//void main() {
//    var c = new Conta();
//    c.setSaldo(100.00); // Era c.saldo = 100.00;
//    c.sacar(50.00);
//    c.depositar(100.00);
 //   IO.println("Saldo: " + c.getSaldo());
//}


void main() {
    var c = new ContaCorrente(100.00);
    c.sacar(50.00);
    c.depositar(100.00);
    IO.println("Saldo: " + c.getSaldo());
}
