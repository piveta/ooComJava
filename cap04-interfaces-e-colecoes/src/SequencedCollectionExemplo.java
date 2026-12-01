void main(){
    SequencedCollection<String> planetas = new LinkedList<>();

    planetas.add("Terra");
    planetas.add("Marte");
    planetas.addFirst("Mercúrio");
    planetas.addLast("Júpiter");

    IO.println("Primeiro planeta: " + planetas.getFirst());
    IO.println("Último planeta: " + planetas.getLast());

    IO.println("Ordem direta:");
    for (var planeta : planetas)
        IO.println(planeta);

    IO.println("Ordem inversa:");
    for (var planeta : planetas.reversed())
        IO.println(planeta);
}