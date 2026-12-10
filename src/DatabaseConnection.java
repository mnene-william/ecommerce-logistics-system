import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DatabaseConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/zodiacs_logistics";
    
    private static final String USER = "zodiacs_app";

    private static final String PASSWORD = System.getenv("ZODIACS_DB_PASSWORD");

     public static Connection getConnection() throws SQLException {

        if (PASSWORD == null || PASSWORD.isEmpty()) {

            throw new SQLException(
                "Database password environment variable is not set."
            );
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}