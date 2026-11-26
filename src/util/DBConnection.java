package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = System.getenv().getOrDefault(
            "EMPLOYEE_DB_URL",
            "jdbc:mysql://localhost:3306/employee_payroll");

    private static final String USERNAME = System.getenv().getOrDefault(
            "EMPLOYEE_DB_USERNAME",
            "root");

    private static final String PASSWORD = System.getenv("EMPLOYEE_DB_PASSWORD");

    public static Connection getConnection() throws SQLException {
        if (PASSWORD == null) {
            throw new SQLException("Set the EMPLOYEE_DB_PASSWORD environment variable.");
        }

        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    public static void main(String[] args) {

        try {
            Connection con = getConnection();

            System.out.println("Database connected successfully!");

            con.close();

        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
    }
}
