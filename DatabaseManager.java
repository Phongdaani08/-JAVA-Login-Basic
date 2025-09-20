

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseManager {
    
   private static final String DB_URL = "jdbc:sqlite:C:/Users/admin/Downloads/NewUser.db";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            throw new SQLException("SQLite JDBC Driver not found.", e);
        }
        return DriverManager.getConnection(DB_URL);
    }
    
    
}
