package com.student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ViewStudents {

    public static void main(String[] args) {

        String sql = "SELECT * FROM student";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            System.out.println("===== STUDENT RECORDS =====");

            while (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                int age = rs.getInt("age");
                String course = rs.getString("course");

                System.out.println("ID: " + id);
                System.out.println("Name: " + name);
                System.out.println("Email: " + email);
                System.out.println("Age: " + age);
                System.out.println("Course: " + course);

                System.out.println("-------------------------");
            }

        } catch (SQLException e) {

            System.out.println("Error retrieving student records!");
            e.printStackTrace();
        }
    }
}
