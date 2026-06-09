import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
  
    private static final String URL = "jdbc:mysql://localhost:3306/empresa?zeroDateTimeBehavior=CONVERT_TO_NULL";
    private static final String USER = "root";
    private static final String PASSWORD = "Admin1234"; 

    public static Connection getConnection() throws SQLException {
        try {
          
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontró el conector de MySQL", e);
        }
    }
}