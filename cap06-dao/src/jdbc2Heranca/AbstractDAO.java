package jdbc2Heranca;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public abstract class AbstractDAO<T> {

	public Connection abrir() throws SQLException {
		var data = new DadosConexao();
		return DriverManager.getConnection(data.servidor(), data.usuario(), data.senha());
	}

	public void executar(String sql, List<Object> parametros) {
		try (var conexao = abrir(); var ps = conexao.prepareStatement(sql)) {
			int count = 1;
			for (Object p : parametros)
				ps.setObject(count++, p);
			ps.execute();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public Collection<T> consultar(String sql) {
		var retorno = new ArrayList<T>();
		try (var conexao = abrir(); var s = conexao.createStatement(); var rs = s.executeQuery(sql)) {
			while (rs.next())
				retorno.add(transformar(rs));
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return retorno;
	}
	
	public abstract void inserir(T t);
	public abstract void alterar(T t);
	public abstract void excluir(T t);
	public abstract Collection<T> buscarTodos();
	protected abstract T transformar(ResultSet rs) throws SQLException;
}

/*
 * public T buscar(T t) { T temp = null; try (var conexao = abrir(); var ps =
 * conexao.prepareStatement(getSqlBusca());) { preencherExclusao(ps, t);
 * ResultSet rs = ps.executeQuery(); if (!rs.next()) return null; temp =
 * preencher(rs); rs.close(); } catch (SQLException e) { e.printStackTrace(); }
 * return temp; }
 */
