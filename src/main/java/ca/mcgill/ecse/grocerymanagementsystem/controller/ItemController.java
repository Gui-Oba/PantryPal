package ca.mcgill.ecse.grocerymanagementsystem.controller;

import ca.mcgill.ecse.grocerymanagementsystem.model.*;

public class ItemController {

    public static void create(String name, boolean isPerishable, int points, int price) {
        GroceryManagementSystem sys = GroceryManagementSystemController.getGroceryManagementSystem();
        if (Item.hasWithName(name)) {
            throw new RuntimeException("Item with name '" + name + "' already exists.");
        }
        new Item(name, 0, price, isPerishable, points, sys);
    }

    public static void updatePrice(String name, int newPrice) {
        Item item = Item.getWithName(name);
        if (item == null) {
            throw new RuntimeException("Item with name '" + name + "' not found.");
        }
        item.setPrice(newPrice);
    }

    public static void updatePoints(String name, int newPoints) {
        Item item = Item.getWithName(name);
        if (item == null) {
            throw new RuntimeException("Item with name '" + name + "' not found.");
        }
        item.setNumberOfPoints(newPoints);
    }

    public static void delete(String name) {
        Item item = Item.getWithName(name);
        if (item == null) {
            throw new RuntimeException("Item with name '" + name + "' not found.");
        }
        item.delete();
    }
}
