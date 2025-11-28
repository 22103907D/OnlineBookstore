package bookstore;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Database utility class providing connection management for the bookstore application.
 * Handles database driver loading and connection creation.
 */
public class DBUtil {
    // MySQL connection configuration (replace with your actual database information)
    private static final String URL = "jdbc:mysql://localhost:3306/books?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root"; // Your MySQL username
    private static final String PASSWORD = ""; // Your MySQL password

    /**
     * Static initializer to load the MySQL JDBC driver.
     * Executes once when the class is loaded into memory.
     */
    static {
        try {
            // Load the MySQL JDBC driver class
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            // Print stack trace if driver class is not found
            e.printStackTrace();
        }
    }

    /**
     * Establishes and returns a connection to the database using the configured parameters.
     * 
     * @return A Connection object to the database
     * @throws SQLException If a database access error occurs or the URL is invalid
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}