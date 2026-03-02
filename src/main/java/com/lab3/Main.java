package com.lab3;

/**
 * Project: Lab 3 - MySQL + MongoDB CRUD
 * Purpose Details: Runs CRUD operations for 3 customers in both databases.
 * Course: (Enter Course Name)
 * Author: (Your Name)
 * Date Developed: 2026-03-01
 * Last Date Changed: 2026-03-01
 * Rev: 1.0
 */
public class Main {

    /**
     * Program entry point. Creates 3 customers and runs CRUD in MySQL and MongoDB.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {

        // 3 Customers
        Customer c1 = new Customer(1, "John", "Smith", "john@gmail.com", "111-111-1111");
        Customer c2 = new Customer(2, "Anna", "Brown", "anna_updated@gmail.com", "222-222-2222");
        Customer c3 = new Customer(3, "Mike", "Davis", "mike@gmail.com", "333-333-3333");

        // Database objects
        MySQLDB mysql = new MySQLDB();
        MongoDB mongo = new MongoDB();

        // -----------------------
        // MySQL CRUD
        // -----------------------
        mysql.createTable();

        mysql.insert(c1);
        mysql.insert(c2);
        mysql.insert(c3);

        System.out.println("\n--- MySQL READ ALL ---");
        mysql.readAll();

        System.out.println("\n--- MySQL UPDATE (id=2) ---");
        mysql.updatePhone(2, "999-999-9999");

        //System.out.println ("\n--- MySQL DELETE (id=3) ---");
        //mysql.delete(3);

        System.out.println("\n--- MySQL FINAL READ ---");
        mysql.readAll();

        // -----------------------
        // MongoDB CRUD
        // -----------------------
        mongo.insert(c1);
        mongo.insert(c2);
        mongo.insert(c3);

        System.out.println("\n--- Mongo READ ALL ---");
        mongo.readAll();

        System.out.println("\n--- Mongo UPDATE (id=2) ---");
        mongo.updatePhone(2, "999-999-9999");

        //System.out.println("\n--- Mongo DELETE (id=3) ---");
        mongo.delete(3);

        System.out.println("\n--- Mongo FINAL READ ---");
        mongo.readAll();
    }
}