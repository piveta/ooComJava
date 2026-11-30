package l5;

import java.sql.DriverManager;
import java.sql.SQLException;

public class DBExemplo {
    public static void main(String[] args) {
        try {
            Class.forName("org.postgresql.Driver1");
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
        } catch (SQLException | ClassNotFoundException e){
            IO.println("Erro! Contate o suporte.");
            IO.println("Mensagem: " + e.getMessage());
            IO.println("Stack Trace: ");
            e.printStackTrace();
        }
    }
}
