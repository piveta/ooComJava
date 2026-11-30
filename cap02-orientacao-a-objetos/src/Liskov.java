public class Liskov {
    static void main() {
        ContaCorrente cc = new ContaCorrente(100.00);
        Conta c = cc;
        cc = (ContaCorrente) c;

        Conta c1 = new ContaCorrente(100.00);
        ContaPoupança cp = (ContaPoupança) c1;
    }
}
