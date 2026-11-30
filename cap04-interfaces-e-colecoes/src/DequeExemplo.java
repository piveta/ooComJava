void main() {
    Deque<String> d = new ArrayDeque<>();
    d.addFirst("Primeiro");
    d.addLast("Meio");
    d.addLast("Último");
    IO.println("Elementos:");
    d.forEach(System.out::println);
    IO.println("\nRemovendo: "+d.removeFirst());
    IO.println("Removendo: "+d.removeLast());
    IO.println("\nElementos:");
    d.forEach(System.out::println);
}