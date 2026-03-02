package com.lab3;

import java.sql.*;

/**
 * Project: Lab 3 - MySQL + MongoDB CRUD
 * Purpose Details: Handles MySQL database operations.
 * Course: (Enter Course Name)
 * Author: (Your Name)
 * Date Developed: 2026-03-01
 * Last Date Changed: 2026-03-01
 * Rev: 1.0
 */
public class MySQLDB {

    private static final String URL =
            "jdbc:mysql://localhost:3306/lab3db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "IST888IST888"; // change this

    /**
     * Creates database and table if they do not exist.
     */
    public void createTable() {
        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/?useSSL=false&serverTimezone=UTC",
                USER, PASS);
             Statement stmt = conn.createStatement()) {

            stmt.execute("CREATE DATABASE IF NOT EXISTS lab3db");
            stmt.execute("USE lab3db");
            stmt.execute("""
                    CREATE TABLE IF NOT EXISTS customers (
                        id INT PRIMARY KEY,
                        firstName VARCHAR(100),
                        lastName VARCHAR(100),
                        email VARCHAR(100),
                        phone VARCHAR(50)
                    )
                    """);

            System.out.println("MySQL ready.");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Inserts a customer into MySQL.
     *
     * @param c customer object
     */
    public void insert(Customer c) {
        String sql = "INSERT INTO customers VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, c.getId());
            ps.setString(2, c.getFirstName());
            ps.setString(3, c.getLastName());
            ps.setString(4, c.getEmail());
            ps.setString(5, c.getPhone());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Displays all customers from MySQL.
     */
    public void readAll() {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM customers")) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("firstName") + " | " +
                                rs.getString("email"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Updates customer phone by ID.
     *
     * @param id customer ID
     * @param newPhone new phone number
     */
    public void updatePhone(int id, String newPhone) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps =
                     conn.prepareStatement("UPDATE customers SET phone=? WHERE id=?")) {

            ps.setString(1, newPhone);
            ps.setInt(2, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Deletes a customer by ID.
     *
     * @param id customer ID
     */
    public void delete(int id) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps =
                     conn.prepareStatement("DELETE FROM customers WHERE id=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}