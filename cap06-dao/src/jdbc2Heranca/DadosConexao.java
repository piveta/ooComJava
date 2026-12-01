package jdbc2Heranca;

public record DadosConexao(String servidor, String usuario, String senha) {
	public DadosConexao() {
		// Remover ou alterar a porta e alterar o usuario e senha...
		this("jdbc:postgresql://localhost:5434/academico", "postgres", "postgres");
	}
}
