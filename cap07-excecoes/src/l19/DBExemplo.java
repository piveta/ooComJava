package l19;

import java.sql.*;

public class DBExemplo {
    public static void main(String[] args)
            throws SQLException { //(*@ \label{exceptions:l19:throws} @*)
        var c = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5434/academico",
                "postgres", "postgres");

        IO.println("Listando os alunos...");
        var s = c.createStatement();
        var rs = s.executeQuery(
                "select * from aluno order by matricula");
        while (rs.next())
            IO.println(rs.getInt("matricula") + " - " +
                    rs.getString("nome"));
        rs.close();
        s.close();
        c.close();
    }
}
