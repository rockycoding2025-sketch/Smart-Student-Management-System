package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Database connection details
    private static final String URL = "jdbc:mysql://localhost:3306/smart_student_management";
    private static final String USERNAME = "root"; // Update this according to your MySQL setup
    private static final String PASSWORD = "rakeshs@18rock"; // Update this according to your MySQL setup

    public static Connection getConnection() {
        Connection connection = null;
        try {
            // Load the MySQL JDBC driver (Optional in newer JDBC versions, but good practice)
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found. Ensure the dependency is added.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Failed to connect to the database. Check your MySQL server and credentials.");
            e.printStackTrace();
        }
        return connection;
    }
}
