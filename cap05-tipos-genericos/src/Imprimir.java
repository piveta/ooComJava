public static <T> void imprimir(List<T> lista) {
    for (T elemento : lista)
        IO.println(elemento);
}

void main(){
    List<Integer> inteiros = List.of(1, 2, 3, 4);
    List<String> nomes = List.of("Maria", "Joaquim", "Carolina");
    imprimir(inteiros);
    imprimir(nomes);
}