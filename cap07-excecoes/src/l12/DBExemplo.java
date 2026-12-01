package l12;

import java.sql.*;

public class DBExemplo {
    public static void main(String[] args) {
        try (var c = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5434/academico",
                "postgres", "postgres");
             var s = c.createStatement();
             var rs = s.executeQuery(
                     "select * from aluno order by matricula");){
            IO.println("Listando os alunos...");
            while (rs.next())
                IO.println(rs.getInt("matricula") + " - " +
                        rs.getString("nome"));
        } catch (SQLException e){
            // TODO Tratar exceções de SQL
        }
    }
}
