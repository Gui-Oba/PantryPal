package ca.mcgill.ecse.grocerymanagementsystem.controller;

import ca.mcgill.ecse.grocerymanagementsystem.model.Customer;
import ca.mcgill.ecse.grocerymanagementsystem.model.GroceryManagementSystem;
import ca.mcgill.ecse.grocerymanagementsystem.model.Item;
import ca.mcgill.ecse.grocerymanagementsystem.model.Manager;
import ca.mcgill.ecse.grocerymanagementsystem.model.Order;
import ca.mcgill.ecse.grocerymanagementsystem.model.OrderItem;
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

	public static void initializeTestData() {
	    GroceryManagementSystem gms = getGroceryManagementSystem();

	    // Add a sample customer
	    User user = new User("john_doe", "password123", "", "", gms);
	    Customer customer = new Customer(user, "123 Main St", 100, gms);
	    gms.addCustomer(customer);

	    // Add sample items
	    Item item1 = new Item("Apple", 50, 1, true, 2, gms);
	    Item item2 = new Item("Banana", 30, 1, true, 1, gms);
	    Item item3 = new Item("Cereal", 20, 5, false, 3, gms);
	    gms.addItem(item1);
	    gms.addItem(item2);
	    gms.addItem(item3);

	    // Add a sample order for the customer
		Order order = new Order(new java.sql.Date(new java.util.Date().getTime()), Order.DeliveryDeadline.InOneDay, gms, customer);
		order.setOrderPlacer(customer);
	    OrderItem orderItem1 = new OrderItem(5, gms, order, item1); // 5 Apples
	    OrderItem orderItem2 = new OrderItem(2, gms, order, item2); // 2 Bananas
	    order.addOrderItem(orderItem1);
	    order.addOrderItem(orderItem2);
	    customer.addOrdersPlaced(order);
	}
}
