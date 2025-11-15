/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.test.model;

/**
 *
 * @author HP
 */
public class Item {
       private static int NEXT_ID = 1;
    private final int id;
    private String name;
    private int quantity;
    private double price;

    public Item(String name, int quantity, double price) {
        this.id = NEXT_ID++;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return String.format("ID: %d | الاسم: %s | الكمية: %d | السعر: %.2f", id, name, quantity, price);
    }
    
}
