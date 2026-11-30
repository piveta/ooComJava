public class Aluno {
    private final Integer matricula;
    private final String nome;

    public Aluno(String nome, int matricula) {
        this.matricula = matricula;
        this.nome = nome;
    }

    @Override
    public String toString() {
        return nome + " (matricula:" + matricula + ")";
    }
}
