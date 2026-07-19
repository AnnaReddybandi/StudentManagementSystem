package com.connection;



import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL = System.getProperty("db.url", "jdbc:mysql://localhost:3306/student_management_db");
    private static final String USERNAME = System.getProperty("db.user", "root");
    private static final String PASSWORD = System.getProperty("db.password", "root");

    private static Connection connection;

    public static Connection getConnection() {

        try {

            if (connection == null || connection.isClosed()) {

                Class.forName("com.mysql.cj.jdbc.Driver");

                connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);

                System.out.println("Database Connected Successfully.");

            }

        } catch (Exception e) {

            System.out.println("Database connection failed. Verify MySQL is running and the credentials are correct.");
            e.printStackTrace();

        }

        return connection;
    }
}