void main() {
    Set<String> estacoes = new HashSet<>();
    estacoes.add("Primavera");
    estacoes.add("Verão");
    estacoes.add("Outono");
    estacoes.add("Inverno");

    Set<String> set = Set.of("Primavera", "Verão",
            "Outono", "Inverno");
    var list = List.of("Primavera", "Verão", "Outono", "Inverno");
    var set1 = Set.copyOf(list);

}