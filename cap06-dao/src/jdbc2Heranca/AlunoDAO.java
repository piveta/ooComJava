package jdbc2Heranca;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collection;
import java.util.List;

public class AlunoDAO extends AbstractDAO<Aluno> {

	@Override
	public void inserir(Aluno a) {
        var sql = """
                  insert into alunos (matricula, nome)
                   values (?, ?)""";
        executar(sql, List.of(a.getMatricula(), a.getNome()));
	}

	@Override
	public void alterar(Aluno a) {
		executar("update alunos set nome = ? where matricula = ?", List.of(a.getNome(), a.getMatricula()));
	}

	@Override
	public void excluir(Aluno a) {
		executar("delete from alunos where matricula = ?", List.of(a.getMatricula()));
	}

	@Override
	public Collection<Aluno> buscarTodos() {
		return consultar("select * from alunos order by matricula");
	}

	@Override
	protected Aluno transformar(ResultSet rs) throws SQLException {
		return new Aluno(rs.getInt("matricula"), rs.getString("nome"));
	}


}
