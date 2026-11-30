void main() {
    Queue<String> fila = new LinkedList<>();
    fila.offer("Ana");
    fila.offer("Carlos");
    fila.offer("Pedro");
    IO.println("Primeiro da fila: " + fila.peek());

    while (!fila.isEmpty())
        IO.println("Em atendimento: " + fila.poll());
}