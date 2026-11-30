public void imprimir(List<?> lista) {
    for (Object obj : lista)
        System.out.println(obj);
}

void main(){
    imprimir(List.of(1, 2, 3));
    imprimir(List.of("A", "B", "C"));
}