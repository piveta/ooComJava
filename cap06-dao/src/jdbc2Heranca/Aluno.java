package jdbc2Heranca;

public class Aluno {
	private Integer matricula;
	private String nome;

	public Aluno(Integer matricula, String nome) {
		setMatricula(matricula);
		setNome(nome);
	}


	public Integer getMatricula() {
		return matricula;
	}


	public void setMatricula(Integer matricula) {
		this.matricula = matricula;
	}


	public String getNome() {
		return nome;
	}


	public void setNome(String nome) {
		this.nome = nome;
	}


	@Override
	public final String toString() {
		return getMatricula() + " - " + getNome();
	}
}
