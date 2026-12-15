
package com.sms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/student_management";

    private static final String USER = "root";

    private static final String PASSWORD =
            System.getenv("DB_PASSWORD");


public static Connection getConnection() {

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection(
                URL, USER, PASSWORD);

        System.out.println("Database connected successfully!");

        return con;

    } catch (ClassNotFoundException | SQLException e) {

        System.out.println("Database connection failed!");
        e.printStackTrace();

        return null;
    }
}


public static void main(String[] args) {
	
    try (Connection con = getConnection()) {

        if (con != null) {
            System.out.println("Connection test successful!");
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

}
