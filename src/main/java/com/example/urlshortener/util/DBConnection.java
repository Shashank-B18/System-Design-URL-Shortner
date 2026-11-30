package com.example.urlshortener.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/url_shortener";

    private static final String USERNAME = "root";

    private static final String PASSWORD = "your_password";

    private static final String DRIVER_CLASS =
            "com.mysql.cj.jdbc.Driver";

    static {
        try {
            Class.forName(DRIVER_CLASS);
        } catch (ClassNotFoundException e) {
            System.err.println(
                    "MySQL JDBC Driver not found in classpath."
            );
            e.printStackTrace();
        }
    }

    private DBConnection() {
    }

    public static Connection getConnection()
            throws SQLException {

        return DriverManager.getConnection(
                URL,
                USERNAME,
                PASSWORD
        );
    }
}