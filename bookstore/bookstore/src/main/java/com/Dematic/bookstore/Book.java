package com.Dematic.bookstore;

// This class represents a Book object
public class Book {

    // These are the properties of a book that API will or receive
    private String name;
    private String author;
    private String barcode;
    private int quantity;
    private double price;

    // Empty constructor (Spring needs this for JSON)
    public Book() {}

    // Constructor to create book easily
    public Book(String name, String author, String barcode, int quantity, double price) {
        this.name = name;
        this.author = author;
        this.barcode = barcode;
        this.quantity = quantity;
        this.price = price;
    }

    // Getter = get value
    public String getName() {
        return name;
    }

    // Setter = set value
    public void setName(String name) {
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getBarcode() {
        return barcode;
    }

    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}