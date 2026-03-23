package com.pharmacy.model;

public class Medicine {
    private int id;
    private String name;
    private String batch;
    private String expiry;
    private double price;
    private int quantity;

    public Medicine(String name, String batch, String expiry, double price, int quantity) {
        this.name = name;
        this.batch = batch;
        this.expiry = expiry;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() { return name; }
    public String getBatch() { return batch; }
    public String getExpiry() { return expiry; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
}
