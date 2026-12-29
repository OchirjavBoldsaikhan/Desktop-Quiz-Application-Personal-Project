package qsa.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    static final String DB_URL = "jdbc:mysql://quizdatabase.c5a66ec6c1yx.us-east-2.rds.amazonaws.com/testsystem";
    static final String USER = "***"; // MySQL username
    static final String PASS = "***"; // MySQL password

    // Method to getConnection a database connection
    public static Connection getConnection() throws SQLException, ClassNotFoundException {
            // Establish and return the database connection
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(DB_URL, USER, PASS);
    }
}
