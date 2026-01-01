package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/college_admission_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Mysql123@##";

    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found. Add the JAR to WEB-INF/lib or Maven dependency.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Connection failed! Check database URL, username, password, and MySQL server.");
            e.printStackTrace();
        }

        if (con == null) {
            System.err.println("Failed to establish database connection.");
        }

        return con;
    }
}
