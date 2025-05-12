package com.interlink.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = 
        "jdbc:sqlserver://localhost\\SQLEXPRESS;" +
        "databaseName=internConnect;" +
        "encrypt=true;trustServerCertificate=true;";

    private static final String USER = "internlink_user";
    private static final String PASS = "link1234";

    public static Connection get() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static void main(String[] args) {
        try (Connection c = get()) {
            System.out.println("Connected to " + c.getMetaData().getDatabaseProductName());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
