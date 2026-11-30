package l4;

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
                    "select * from aluo order by matricula");
            while (rs.next())
                IO.println(rs.getInt("matricula") + " - " +
                        rs.getString("nome"));
            rs.close();
            s.close();
            c.close();
        } catch (SQLException e){
            IO.println("SQLException capturada!");
            IO.println("Mensagem: " + e.getMessage()); //(*@ \label{exceptions:l4:msgErro} @*)
            IO.println("SQLState: " + e.getSQLState()); //(*@ \label{exceptions:l4:estadoSQL} @*)
            IO.println("Código de erro: " + e.getErrorCode()); //(*@ \label{exceptions:l4:errorCode} @*)
        }
    }
}
