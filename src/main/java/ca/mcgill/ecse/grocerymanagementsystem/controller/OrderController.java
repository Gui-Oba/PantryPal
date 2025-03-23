package ca.mcgill.ecse.grocerymanagementsystem.controller;

import java.sql.*;
import ca.mcgill.ecse.grocerymanagementsystem.model.*;
import ca.mcgill.ecse.grocerymanagementsystem.model.Order.DeliveryDeadline;

public class OrderController {


	public static void createOrder(String creatorUsername, DeliveryDeadline deadline) {

		//User user = User.getWithUsername(creatorUsername);
		GroceryManagementSystem gms = GroceryManagementSystemController.getGroceryManagementSystem();
		// Finds the custom er placing the order
		Customer orderPlacer = null;
		for (Customer customer : gms.getCustomers()) {
			User u = customer.getUser();
			String username = u.getUsername();
			if (username.equals(creatorUsername)) {
				orderPlacer = customer;
				break;
			}
		}

		// If customer was not found
		if (orderPlacer == null) {
			throw new IllegalArgumentException("Customer with username '" + creatorUsername + "' not found.");
		}

		// Create a new order marked with current date
		Date currentDate = new Date(System.currentTimeMillis());
		Order newOrder = new Order(currentDate, deadline, gms, orderPlacer);

		// Add new order to the system
		gms.addOrder(newOrder);

		System.out.println("Order #" + newOrder.getOrderNumber() + " created successfully.");

	}

	public static void deleteOrder(int orderNumber) {

		// Helper method finds the order from its number
		Order orderToRemove = findOrderByNumber(orderNumber);
		GroceryManagementSystem gms = GroceryManagementSystemController.getGroceryManagementSystem();
		// Remove then delete order
		gms.removeOrder(orderToRemove);
		orderToRemove.delete();

		System.out.println("Order #" + orderNumber + " deleted successfully.");

	}

	public static void addItemToOrder(int orderNumber, String itemName) {
	
		Order order = findOrderByNumber(orderNumber);

		if (order == null) {
            throw new GroceryStoreException("there is no order with number \"" + orderNumber + "\"");
        }

		// Get the item form its name
		Item item = Item.getWithName(itemName);
		if (item == null) {
			throw new GroceryStoreException("there is no item called \"" + itemName + "\"");
		}
		GroceryManagementSystem gms = GroceryManagementSystemController.getGroceryManagementSystem();
		// Update order with item, assume quantity 1
		order.addOrderItem(1, gms, item);
	}

	public static void updateQuantityInOrder(int orderNumber, String itemName, int newQuantity) {
	
		Order order = findOrderByNumber(orderNumber);

		if (order == null) {
            throw new GroceryStoreException("there is no order with number \"" + orderNumber + "\"");
        }

		Item item = Item.getWithName(itemName);
		if (item == null) {
            throw new GroceryStoreException("there is no item called \"" + itemName + "\"");
        }
		
		OrderItem orderItem = findOrderItem(order, itemName);

		if (newQuantity <= 0) {
			order.removeOrderItem(orderItem);
		} else {
			orderItem.setQuantity(newQuantity);
		}
	}

	// Helper method to find the order from its order number
	private static Order findOrderByNumber(int orderNumber) {
		GroceryManagementSystem gms = GroceryManagementSystemController.getGroceryManagementSystem();
		for (Order order : gms.getOrders()) {
			if (order.getOrderNumber() == orderNumber) {
				return order;
			}	
		}
		throw new GroceryStoreException("there is no order with number \"" + orderNumber + "\"");
	}

	// Helper method to find the item in the order
	private static OrderItem findOrderItem(Order order, String itemName) {
		for (OrderItem orderItem : order.getOrderItems()) {
			if (orderItem.getItem().getName().equals(itemName)) {
				return orderItem;
			}
		}
		throw new GroceryStoreException("order does not include item \"" + itemName + "\"");
	}
}
