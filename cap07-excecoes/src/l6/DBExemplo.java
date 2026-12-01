package l6;

import java.sql.DriverManager;
import java.sql.SQLException;

public class DBExemplo {
    public static void main(String[] args) {
        try {
            Class.forName("org.postgresql.Driver");
            var c = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5434/academico",
                    "postgres", "postgres");

            IO.println("Listando os alunos...");
            var s = c.createStatement();
            var rs = s.executeQuery(
                    "select * from alno order by matricula");
            while (rs.next())
                IO.println(rs.getInt("matricula") + " - " +
                        rs.getString("nome"));
            rs.close();
            s.close();
            c.close();
        } catch (SQLException e){
            IO.println("SQLException capturada!");
            IO.println("Mensagem: " + e.getMessage());
            IO.println("SQLState: " + e.getSQLState());
            IO.println("Código de erro: " + e.getErrorCode());
        } catch (ClassNotFoundException e){
            IO.println("Erro ao carregar o Driver JDBC!");
            IO.println("Contate o suporte de banco de dados.");
            IO.println("Mensagem: " + e.getMessage());
            IO.println("Stack Trace: ");
            e.printStackTrace();
        }
    }
}
