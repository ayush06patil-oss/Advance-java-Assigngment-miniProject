package com.student;

import java.sql.*;
import java.util.Scanner;

public class StudentDB {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("     STUDENT MANAGEMENT SYSTEM");
        System.out.println("====================================");

        try (Connection con = DBConnection.getConnection()) {
            System.out.println("Database connected successfully!");

            while (true) {
                showMenu();
                int choice = readInt("Enter your choice: ");

                try {
                    switch (choice) {
                        case 1 -> addStudent(con);
                        case 2 -> viewStudents(con);
                        case 3 -> searchStudent(con);
                        case 4 -> updateStudent(con);
                        case 5 -> deleteStudent(con);
                        case 6 -> showMetadata(con);
                        case 7 -> {
                            System.out.println("Thank you for using Student Management System!");
                            return;
                        }
                        default -> System.out.println("Invalid choice. Please try again.");
                    }
                } catch (SQLException e) {
                    System.out.println("Database error: " + e.getMessage());
                }
            }
        } catch (SQLException e) {
            System.out.println("Could not connect to database.");
            System.out.println("Check MySQL is running and DBConnection.java credentials are correct.");
            System.out.println("Details: " + e.getMessage());
        }
    }

    private static void showMenu() {
        System.out.println("\n------------- MAIN MENU -------------");
        System.out.println("1. Add New Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID or Name");
        System.out.println("4. Update Student Details");
        System.out.println("5. Delete Student");
        System.out.println("6. Display Table Metadata");
        System.out.println("7. Exit");
        System.out.println("-------------------------------------");
    }

    private static void addStudent(Connection con) throws SQLException {
        System.out.println("\n--- Add New Student ---");
        String name = readNonEmpty("Enter name: ");
        String email = readEmail();
        int age = readPositiveInt("Enter age: ");
        String course = readNonEmpty("Enter course: ");
        double marks = readMarks("Enter marks (0-100): ");

        String sql = "INSERT INTO students (name, email, age, course, marks) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setInt(3, age);
            ps.setString(4, course);
            ps.setDouble(5, marks);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Student added successfully!" : "Student was not added.");
        }
    }

    private static void viewStudents(Connection con) throws SQLException {
        System.out.println("\n--- All Students ---");
        String sql = "SELECT id, name, email, age, course, marks FROM students";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            printStudents(rs);
        }
    }

    private static void searchStudent(Connection con) throws SQLException {
        System.out.println("\n--- Search Student ---");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");
        int choice = readInt("Choose search type: ");

        String sql;
        try (PreparedStatement ps = (choice == 1)
                ? con.prepareStatement("SELECT id, name, email, age, course, marks FROM students WHERE id = ?")
                : con.prepareStatement("SELECT id, name, email, age, course, marks FROM students WHERE name LIKE ?")) {
            if (choice == 1) {
                ps.setInt(1, readPositiveInt("Enter student ID: "));
            } else if (choice == 2) {
                String name = readNonEmpty("Enter student name (or part of name): ");
                ps.setString(1, "%" + name + "%");
            } else {
                System.out.println("Invalid search option.");
                return;
            }

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.isBeforeFirst()) {
                    System.out.println("No student found.");
                } else {
                    printStudents(rs);
                }
            }
        }
    }

    private static void updateStudent(Connection con) throws SQLException {
        System.out.println("\n--- Update Student Details ---");
        int id = readPositiveInt("Enter student ID to update: ");

        String checkSql = "SELECT id, name, email, age, course, marks FROM students WHERE id = ?";
        try (PreparedStatement check = con.prepareStatement(checkSql)) {
            check.setInt(1, id);
            try (ResultSet rs = check.executeQuery()) {
                if (!rs.next()) {
                    System.out.println("Student not found.");
                    return;
                }
                System.out.println("Current record: " + rs.getString("name")
                        + " | " + rs.getString("course")
                        + " | Marks: " + rs.getDouble("marks"));
            }
        }

        String name = readNonEmpty("Enter new name: ");
        String email = readEmail();
        int age = readPositiveInt("Enter new age: ");
        String course = readNonEmpty("Enter new course: ");
        double marks = readMarks("Enter new marks (0-100): ");

        String sql = "UPDATE students SET name = ?, email = ?, age = ?, course = ?, marks = ? WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setInt(3, age);
            ps.setString(4, course);
            ps.setDouble(5, marks);
            ps.setInt(6, id);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Student updated successfully!" : "No record updated.");
        }
    }

    private static void deleteStudent(Connection con) throws SQLException {
        System.out.println("\n--- Delete Student ---");
        int id = readPositiveInt("Enter student ID to delete: ");

        String sql = "DELETE FROM students WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Student deleted successfully!" : "Student ID not found.");
        }
    }

    private static void showMetadata(Connection con) throws SQLException {
        System.out.println("\n--- Student Table Metadata ---");
        String sql = "SELECT * FROM students";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            ResultSetMetaData md = rs.getMetaData();
            System.out.println("Total columns: " + md.getColumnCount());
            System.out.println("----------------------------------------------");
            for (int i = 1; i <= md.getColumnCount(); i++) {
                System.out.printf("%-15s : %s%n",
                        md.getColumnName(i), md.getColumnTypeName(i));
            }
            System.out.println("----------------------------------------------");
        }
    }

    private static void printStudents(ResultSet rs) throws SQLException {
        ResultSetMetaData md = rs.getMetaData();
        int columns = md.getColumnCount();

        for (int i = 1; i <= columns; i++) {
            System.out.printf("%-18s", md.getColumnName(i));
        }
        System.out.println();
        System.out.println("--------------------------------------------------------------------------------");

        boolean found = false;
        while (rs.next()) {
            found = true;
            for (int i = 1; i <= columns; i++) {
                Object value = rs.getObject(i);
                System.out.printf("%-18s", value == null ? "NULL" : value.toString());
            }
            System.out.println();
        }
        if (!found) {
            System.out.println("No student records available.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static int readPositiveInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value > 0) return value;
            System.out.println("Value must be greater than 0.");
        }
    }

    private static double readMarks(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(sc.nextLine().trim());
                if (value >= 0 && value <= 100) return value;
                System.out.println("Marks must be between 0 and 100.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter valid marks.");
            }
        }
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = sc.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }

    private static String readEmail() {
        while (true) {
            String email = readNonEmpty("Enter email: ");
            if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                return email;
            }
            System.out.println("Please enter a valid email address.");
        }
    }
}
