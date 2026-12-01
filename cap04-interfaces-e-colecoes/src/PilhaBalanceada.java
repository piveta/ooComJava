public static boolean balanceada(String expressao) {
    Deque<Character> pilha = new ArrayDeque<>();
    for (char c : expressao.toCharArray())
        if (c == '(')
            pilha.push(c);
        else if (c == ')') {
            if (pilha.isEmpty())
                return false;
            pilha.pop();
        }
    return pilha.isEmpty();
}

public void main() {
    var a = "((a + (b)) * c)";
    var b = "((a - b)";
    IO.println("Expressão: " + a + "\nBalanceada: "
            + (balanceada(a) ? "Sim" : "Não"));
    IO.println("\nExpressão: " + b + "\nBalanceada: "
            + (balanceada(b) ? "Sim" : "Não"));
}