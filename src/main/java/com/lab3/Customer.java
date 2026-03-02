package com.lab3;

/**
 * Project: Lab 3 - MySQL + MongoDB CRUD
 * Purpose Details: Customer model for a retail shopping store.
 * Course: (Enter Course Name)
 * Author: (Your Name)
 * Date Developed: 2026-03-01
 * Last Date Changed: 2026-03-01
 * Rev: 1.0
 */
public class Customer {

    /**
     * Unique customer ID.
     */
    private int id;

    /**
     * Customer first name.
     */
    private String firstName;

    /**
     * Customer last name.
     */
    private String lastName;

    /**
     * Customer email address.
     */
    private String email;

    /**
     * Customer phone number.
     */
    private String phone;

    /**
     * Default constructor.
     */
    public Customer() {}

    /**
     * Constructor that initializes all fields.
     *
     * @param id Customer ID
     * @param firstName Customer first name
     * @param lastName Customer last name
     * @param email Customer email
     * @param phone Customer phone
     */
    public Customer(int id, String firstName, String lastName,
                    String email, String phone) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
    }

    /**
     * Gets customer ID.
     * @return customer ID
     */
    public int getId() { return id; }

    /**
     * Sets customer ID.
     * @param id customer ID
     */
    public void setId(int id) { this.id = id; }

    /**
     * Gets first name.
     * @return first name
     */
    public String getFirstName() { return firstName; }

    /**
     * Sets first name.
     * @param firstName first name
     */
    public void setFirstName(String firstName) { this.firstName = firstName; }

    /**
     * Gets last name.
     * @return last name
     */
    public String getLastName() { return lastName; }

    /**
     * Sets last name.
     * @param lastName last name
     */
    public void setLastName(String lastName) { this.lastName = lastName; }

    /**
     * Gets email.
     * @return email
     */
    public String getEmail() { return email; }

    /**
     * Sets email.
     * @param email email
     */
    public void setEmail(String email) { this.email = email; }

    /**
     * Gets phone number.
     * @return phone number
     */
    public String getPhone() { return phone; }

    /**
     * Sets phone number.
     * @param phone phone number
     */
    public void setPhone(String phone) { this.phone = phone; }

    /**
     * Returns formatted customer string.
     *
     * @return formatted customer
     */
    @Override
    public String toString() {
        return id + " | " + firstName + " " + lastName +
                " | " + email + " | " + phone;
    }
}