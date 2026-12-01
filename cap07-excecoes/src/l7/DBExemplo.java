package l7;

import java.sql.*;

public class DBExemplo {
    public static void main(String[] args) {
        Connection c = null;
        Statement s = null;
        ResultSet rs = null;
        try {
            c = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5434/academico",
                    "postgres", "postgres");

            IO.println("Listando os alunos...");
            s = c.createStatement();
            rs = s.executeQuery(
                    "select * from aluo order by matricula");
            while (rs.next())
                IO.println(rs.getInt("matricula") + " - " +
                        rs.getString("nome"));
        } catch (SQLException e) {
            IO.println("SQLException capturada!");
            IO.println("Mensagem: " + e.getMessage()); //(*@ \label{exceptions:l4:msgErro} @*)
            IO.println("SQLState: " + e.getSQLState()); //(*@ \label{exceptions:l4:estadoSQL} @*)
            IO.println("Código de erro: " + e.getErrorCode()); //(*@ \label{exceptions:l4:errorCode} @*)
        } finally {
          //  rs.close();
          //  s.close();
          //  c.close();
        }
    }
}
