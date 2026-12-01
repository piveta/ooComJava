void main() {
    var c = new ContaCorrente(100.00);
    c.sacar(50.00);
    IO.println("Saldo: " + c.getSaldo());
}