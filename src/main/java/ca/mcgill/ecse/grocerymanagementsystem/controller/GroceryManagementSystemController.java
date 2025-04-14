package ca.mcgill.ecse.grocerymanagementsystem.controller;

import ca.mcgill.ecse.grocerymanagementsystem.model.GroceryManagementSystem;
import ca.mcgill.ecse.grocerymanagementsystem.model.Manager;
import ca.mcgill.ecse.grocerymanagementsystem.model.Order;
import ca.mcgill.ecse.grocerymanagementsystem.model.User;


public class GroceryManagementSystemController {
	private static GroceryManagementSystem system;
	
	public static GroceryManagementSystem getGroceryManagementSystem() {
		if (system == null) {
			system = new GroceryManagementSystem();
			User managerUser = new User("manager", "manager", "", "", system);
			new Manager(managerUser, system);
		}
		return system;
	}
	
	public static void resetSystem() {
		if (system != null) {
			system.delete();
			system = null;
		}
	}

	/**
	 * Initializes the system with some test data.
	 */
	// This method is for testing purposes only.
	public static void initializeTestData() {
	    try {
	        GroceryManagementSystem gms = getGroceryManagementSystem();

	        // Add sample customers
	        UserController.registerNewCustomer("customer1", "password1", "123 Main St");
	        UserController.registerNewCustomer("customer2", "password2", "456 Elm St");
	        UserController.registerNewCustomer("customer3", "password3", "789 Oak St");

	        // Add sample employees
	        UserController.registerNewEmployee("employee1");
	        UserController.registerNewEmployee("employee2");
	        UserController.registerNewEmployee("employee3");

	        // Add sample items
	        ItemController.create("Apple", true, 2, 100); // 100 cents = $1
	        ItemController.updateQuantityII("Apple", 50); // Set quantity to 50
	        ItemController.create("Banana", true, 1, 50); // 50 cents = $0.50
	        ItemController.updateQuantityII("Banana", 30); // Set quantity to 30
	        ItemController.create("Cereal", false, 3, 500); // 500 cents = $5
	        ItemController.updateQuantityII("Cereal", 20); // Set quantity to 20
	        ItemController.create("Milk", true, 2, 200); // 200 cents = $2
	        ItemController.updateQuantityII("Milk", 40); // Set quantity to 40
	        ItemController.create("Bread", false, 1, 150); // 150 cents = $1.50
	        ItemController.updateQuantityII("Bread", 25); // Set quantity to 25

	        // Simulate previously ordered items for customer1
	        OrderController.createOrder("customer1", Order.DeliveryDeadline.SameDay);
	        OrderController.addItemToOrder(1, "Apple");
	        OrderController.addItemToOrder(1, "Banana");

	        // Simulate previously ordered items for customer2
	        OrderController.createOrder("customer2", Order.DeliveryDeadline.InTwoDays);
	        OrderController.addItemToOrder(2, "Cereal");
	        OrderController.addItemToOrder(2, "Milk");

	        // Set a default current user (e.g., customer1)
	        User defaultUser = User.getWithUsername("customer1"); // Retrieve customer1
	        UserController.setCurrentUser(defaultUser); // Set customer1 as the current user

	        System.out.println("Test data initialized with sample users, items, and orders.");
	    } catch (Exception e) {
	        System.err.println("An error occurred while initializing test data:");
	        e.printStackTrace();
	    }
	}
}
