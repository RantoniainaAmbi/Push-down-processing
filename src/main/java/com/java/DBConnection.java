package com.java;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private String jdbcURl = System.getenv("JDBC_URl");
    private String user = System.getenv("USER");
    private String password = System.getenv("PASSWORD");

    public Connection getConnection() {
        try {
            return DriverManager.getConnection("JDBC_URL", "USER", "PASSWORD");
        }catch(SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
