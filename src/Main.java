package com.example;

import java.sql.*;
import java.util.Scanner;

public class Main {
    private static final String CONNECTION_URL = "jdbc:mysql://localhost:3306/ebookdb";
    private static final String USER = "root";
    private static final String PASSWORD = "password";

    public static void main(String[] args) {
        try (Connection connection = DriverManager.getConnection(CONNECTION_URL, USER, PASSWORD)) {
            System.out.println("Connected to database.");
            runMenu(connection);
        } catch (SQLException ex) {
            System.err.println("Database connection failed: " + ex.getMessage());
        }
    }

    private static void runMenu(Connection connection) throws SQLException {
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("\nStudent CRUD Menu");
                System.out.println("1. Create student");
                System.out.println("2. Read students");
                System.out.println("3. Update student");
                System.out.println("4. Delete student");
                System.out.println("5. Exit");
                System.out.print("Select option: ");
                String option = scanner.nextLine();

                switch (option) {
                    case "1" -> createStudent(connection, scanner);
                    case "2" -> listStudents(connection);
                    case "3" -> updateStudent(connection, scanner);
                    case "4" -> deleteStudent(connection, scanner);
                    case "5" -> {
                        System.out.println("Exiting.");
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            }
        }
    }

    private static void createStudent(Connection connection, Scanner scanner) throws SQLException {
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();

        String sql = "INSERT INTO students (name, email) VALUES (?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.executeUpdate();
            System.out.println("Student created.");
        }
    }

    private static void listStudents(Connection connection) throws SQLException {
        String sql = "SELECT id, name, email FROM students";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.printf("%d | %s | %s%n", rs.getInt("id"), rs.getString("name"), rs.getString("email"));
            }
        }
    }

    private static void updateStudent(Connection connection, Scanner scanner) throws SQLException {
        System.out.print("Student ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("New name: ");
        String name = scanner.nextLine();
        System.out.print("New email: ");
        String email = scanner.nextLine();

        String sql = "UPDATE students SET name = ?, email = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setInt(3, id);
            stmt.executeUpdate();
            System.out.println("Student updated.");
        }
    }

    private static void deleteStudent(Connection connection, Scanner scanner) throws SQLException {
        System.out.print("Student ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        String sql = "DELETE FROM students WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Student deleted.");
        }
    }
}
