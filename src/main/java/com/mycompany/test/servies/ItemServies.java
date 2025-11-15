/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.test.servies;

import com.mycompany.test.model.Item;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author HP
 */
public class ItemServies {
     private final List<Item> items = new ArrayList<>();

    public Item addItem(String name, int quantity, double price) {
        Item it = new Item(name, quantity, price);
        items.add(it);
        return it;
    }

    public boolean updateItem(int id, String name, int quantity, double price) {
        Optional<Item> opt = findById(id);
        if (opt.isPresent()) {
            Item it = opt.get();
            it.setName(name);
            it.setQuantity(quantity);
            it.setPrice(price);
            return true;
        }
        return false;
    }

    public boolean deleteItem(int id) {
        Optional<Item> opt = findById(id);
        if (opt.isPresent()) {
            items.remove(opt.get());
            return true;
        }
        return false;
    }

    public List<Item> listItems() {
        return new ArrayList<>(items);
    }

    public Optional<Item> findById(int id) {
        return items.stream().filter(i -> i.getId() == id).findFirst();
    }

    public void seedSampleData() {
        addItem("قلم", 50, 0.50);
        addItem("دفتر", 30, 1.25);
        addItem("ممحاة", 100, 0.20);
    }
    
}
