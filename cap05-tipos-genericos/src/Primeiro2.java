public static <T> T primeiro(List<T> lista) {
    return lista.isEmpty() ? null : lista.get(0);
}

void main(){
    IO.println(primeiro(List.of(1, 2, 3, 4)));
    IO.println(primeiro(List.of("Maria", "Joaquim", "Carolina")));
}
