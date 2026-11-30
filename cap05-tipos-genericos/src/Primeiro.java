public static <T> T primeiro(List<T> lista) {
    return lista.isEmpty() ? null : lista.get(0);
}

void main(){
    List<Integer> inteiros = List.of(1, 2, 3, 4);
    List<String> nomes = List.of("Maria", "Joaquim", "Carolina");
    Integer inteiro = primeiro(inteiros);
    String nome = primeiro(nomes);
    IO.println(inteiro);
    IO.println(nome);
}
