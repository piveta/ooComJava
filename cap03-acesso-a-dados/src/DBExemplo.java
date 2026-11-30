import java.sql.DriverManager;
import java.sql.SQLException;

public class DBExemplo {
    public static void main(String[] args)
            throws SQLException {
        var c = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5434/academico",
                "postgres", "postgres");

        IO.println("Inserindo alunos...");
        var p = c.prepareStatement(
                "insert into aluno(matricula, nome) values (?, ?)");
        p.setInt(1, 1);
        p.setString(2, "Maria");
        p.execute();
        p.setInt(1, 2);
        p.setString(2, "Pedro");
        p.execute();
        p.setInt(1, 3);
        p.setString(2, "João");
        p.execute();

        IO.println("Listando os alunos...");
        var s = c.createStatement();
        var rs = s.executeQuery(
                "select * from aluno order by matricula");
        while (rs.next())
            IO.println(rs.getInt("matricula") + " - " +
                    rs.getString("nome"));

        IO.println("Alterando um aluno...");
        p = c.prepareStatement(
                "update aluno set nome = ? where matricula = ?");
        p.setInt(2, 1);
        p.setString(1, "Maria da Silva");
        p.execute();

        IO.println("Listando os alunos...");
        rs = s.executeQuery(
                "select * from aluno order by matricula");
        while (rs.next())
            IO.println(rs.getInt("matricula") + " - " +
                    rs.getString("nome"));

        IO.println("Apagando todos os alunos...");
        s.executeUpdate("delete from aluno");

        rs.close();
        s.close();
        p.close();
        c.close();
    }
}
