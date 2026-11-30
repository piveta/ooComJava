public static <T extends Number> Double multiplicar(List<T> lista) {
    Double produto = 1.0;
    for (T numero : lista)
        produto *= numero.doubleValue();
    return produto;
}

void main(){
    IO.println(multiplicar(List.of(1, 2, 3, 4)));
    IO.println(multiplicar(List.of(1.1, 2.2, 3.5)));
}
