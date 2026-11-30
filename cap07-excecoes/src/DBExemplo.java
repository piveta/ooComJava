import java.sql.DriverManager;
import java.sql.SQLException;

public class DBExemplo {
    public static void main(String[] args) {
        try {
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
        } catch (SQLException e){
            // TODO Tratar exceções de SQL
            e.printStackTrace();
        }
    }
}
