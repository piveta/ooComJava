void main() {
    IO.println(idade("80"));
    IO.println(idade(10));
    IO.println(idade(null));
    IO.println(idade(10.2));
}

private static String idade(Object idadeObj) {
    return switch (idadeObj) {
        case Integer i when i >= 65 -> "[Integer] Maior de idade: " +
                i + "\nAcesso prioritário concedido.";
        case Integer i when i >= 18 -> "[Integer] Maior de idade: " +
                i + "\nAcesso concedido.";
        case Integer i -> "[Integer] Menor de idade: " +
                i + "\nAcesso negado.";
        case String s -> "[String] Idade informada como texto: " + s;
        case null -> "[null] Idade não informada";
        default -> "Tipo de dado inesperado: " +
                idadeObj.getClass().getName();
    };
}