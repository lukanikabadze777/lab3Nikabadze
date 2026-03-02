package com.lab3;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import org.bson.Document;

/**
 * Project: Lab 3 - MySQL + MongoDB CRUD
 * Purpose Details: Handles MongoDB database operations.
 * Course: (Enter Course Name)
 * Author: (Your Name)
 * Date Developed: 2026-03-01
 * Last Date Changed: 2026-03-01
 * Rev: 1.0
 */
public class MongoDB {

    /**
     * MongoDB connection string (default local).
     */
    private static final String URI = "mongodb://localhost:27017";

    /**
     * Database name.
     */
    private static final String DB_NAME = "lab3db";

    /**
     * Collection name.
     */
    private static final String COL_NAME = "customers";

    /**
     * Inserts a customer into MongoDB.
     *
     * @param c customer object
     */
    public void insert(Customer c) {
        try (MongoClient client = MongoClients.create(URI)) {

            MongoDatabase db = client.getDatabase(DB_NAME);
            MongoCollection<Document> col = db.getCollection(COL_NAME);

            Document doc = new Document("id", c.getId())
                    .append("firstName", c.getFirstName())
                    .append("lastName", c.getLastName())
                    .append("email", c.getEmail())
                    .append("phone", c.getPhone());

            col.insertOne(doc);
            System.out.println("Mongo Inserted: " + doc.toJson());
        } catch (Exception e) {
            System.out.println("Mongo Insert Error: " + e.getMessage());
        }
    }

    /**
     * Reads and prints all customers from MongoDB.
     */
    public void readAll() {
        try (MongoClient client = MongoClients.create(URI)) {

            MongoDatabase db = client.getDatabase(DB_NAME);
            MongoCollection<Document> col = db.getCollection(COL_NAME);

            System.out.println("Mongo Data:");
            for (Document d : col.find()) {
                System.out.println(d.toJson());
            }
        } catch (Exception e) {
            System.out.println("Mongo Read Error: " + e.getMessage());
        }
    }

    /**
     * Updates a customer's phone number by id.
     *
     * @param id customer id
     * @param newPhone new phone number
     */
    public void updatePhone(int id, String newPhone) {
        try (MongoClient client = MongoClients.create(URI)) {

            MongoDatabase db = client.getDatabase(DB_NAME);
            MongoCollection<Document> col = db.getCollection(COL_NAME);

            col.updateOne(
                    Filters.eq("id", id),
                    new Document("$set", new Document("phone", newPhone))
            );

            System.out.println("Mongo Updated: id=" + id);
        } catch (Exception e) {
            System.out.println("Mongo Update Error: " + e.getMessage());
        }
    }

    /**
     * Deletes a customer by id.
     *
     * @param id customer id
     */
    public void delete(int id) {
        try (MongoClient client = MongoClients.create(URI)) {

            MongoDatabase db = client.getDatabase(DB_NAME);
            MongoCollection<Document> col = db.getCollection(COL_NAME);

            col.deleteOne(Filters.eq("id", id));
            System.out.println("Mongo Deleted: id=" + id);
        } catch (Exception e) {
            System.out.println("Mongo Delete Error: " + e.getMessage());
        }
    }
}