package hospital.management.system.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConniction { 

    public static Connection getConnection() throws SQLException {
        try {
            
            Class.forName("org.sqlite.JDBC");
            
            
            String currentDir = System.getProperty("user.dir");
            
            
            String url = "jdbc:sqlite:" + currentDir + "/Patient";
            
            return DriverManager.getConnection(url);
        } catch (ClassNotFoundException | SQLException e) {
            throw new SQLException("Database connection error: " + e.getMessage());
        }
    }
}