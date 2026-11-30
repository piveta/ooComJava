package l17;

import java.io.IOException;

public class ExemploExcecaoGenerica {
    public static <E extends Exception> void lancar(E excecao)
            throws E {
        // Faz alguma lógica e lança a exceção recebida
        throw excecao;
    }
    public static void main(String[] args) {
        try {
            // Chamada passando uma exceção concreta
            lancar(new IllegalArgumentException
                    ("Erro de argumento"));
        } catch (IllegalArgumentException e) {
            IO.println("Pegou IllegalArgumentException: "
                    + e.getMessage());
        }
        try {
            // Outra chamada com outra exceção
            lancar(new IOException("Erro de I/O"));
        } catch (IOException e) {
            IO.println("Pegou IOException: " + e.getMessage());
        }
    }
}
