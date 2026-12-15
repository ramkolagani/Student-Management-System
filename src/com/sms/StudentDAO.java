
package com.sms;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudentDAO {

    public boolean addStudent(Student student) {

        String sql = "INSERT INTO students (id, name, age) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, student.getId());
                ps.setString(2, student.getName());
                ps.setInt(3, student.getAge());

                int rows = ps.executeUpdate();

                return rows > 0;
            }
        }
            
        catch (SQLException e) {

            if (e.getErrorCode() == 1062) {
                System.out.println("Student ID already exists!");
            } else {
                System.out.println("Unable to add student!");
                System.err.println("Error: " + e.getMessage());
            }

            return false;
        }
    }
        
    


public void viewAllStudents() {

    String sql = "SELECT * FROM students";

    try (Connection con = DBConnection.getConnection()) {

        if (con == null) {
            System.out.println("Database connection failed!");
            return;
        }

        try (PreparedStatement ps = con.prepareStatement(sql);
             java.sql.ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- Student Records ---");

            boolean found = false;

            while (rs.next()) {

                found = true;

                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");

                System.out.println("ID: " + id);
                System.out.println("Name: " + name);
                System.out.println("Age: " + age);
                System.out.println("-------------------");
            }

            if (!found) {
                System.out.println("No student records found!");
            }

        }

    } catch (SQLException e) {
        System.out.println("Unable to retrieve student records.");
        System.err.println("Error: " + e.getMessage());
    }
}



public void searchStudent(int id) {

    String sql = "SELECT * FROM students WHERE id = ?";

    try (Connection con = DBConnection.getConnection()) {

        if (con == null) {
            System.out.println("Database connection failed!");
            return;
        }

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (java.sql.ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    System.out.println("Student Found!");
                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Age: " + rs.getInt("age"));

                } else {
                    System.out.println("Student not found!");
                }
            }
        }

    } catch (SQLException e) {
        System.out.println("Unable to search student due to a database error.");
        System.err.println("Error: " + e.getMessage());
    }
}



public void updateStudent(int id, String name, int age) {

    String sql = "UPDATE students SET name = ?, age = ? WHERE id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setInt(3, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student not found!");
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

public void deleteStudent(int id) {

    String sql = "DELETE FROM students WHERE id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}


}

