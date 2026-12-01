package jdbc1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AlunoDAO {
    // Consultas SQL - Operações CRUD
    private String sqlInsert =
            "insert into aluno (matricula, nome) values (?, ?)";
    private String sqlSelect =
            "select * from aluno order by matricula";
    private String sqlUpdate =
            "update aluno set nome = ? where matricula = ?";
    private String sqlDelete =
            "delete from aluno where matricula = ?";
    // Abre a conexão com o banco de dados
    private Connection abrir() throws SQLException {
        var data = new DadosConexao();
        return DriverManager.getConnection(data.servidor(),
                data.usuario(), data.senha()
        );
    }
    // Inserção de aluno
    public void inserir(Aluno a) {
        try (var conn = abrir();
             var p = conn.prepareStatement(sqlInsert);) {
            p.setInt(1, a.getMatricula());
            p.setString(2, a.getNome());
            p.execute();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    // Alteração de aluno
    public void alterar(Aluno a) {
        try (var conn = abrir();
             var p = conn.prepareStatement(sqlUpdate);) {
            p.setString(1, a.getNome());
            p.setInt(2, a.getMatricula());
            p.execute();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    // Exclusão de aluno
    public void excluir(Aluno a) {
        try (var conn = abrir();
             var p = conn.prepareStatement(sqlDelete);) {
            p.setInt(1, a.getMatricula());
            p.execute();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    // Busca/Listagem de alunos
    public List<Aluno> buscarTodos() {
        var alunos = new ArrayList<Aluno>();
        try (var conn = abrir(); var s = conn.createStatement();
             var rs = s.executeQuery(sqlSelect);) {
            while (rs.next())
                alunos.add(
                        new Aluno(rs.getInt("matricula"),
                                rs.getString("nome")));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return alunos;
    }
}
