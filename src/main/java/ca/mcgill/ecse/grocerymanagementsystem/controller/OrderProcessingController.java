package ca.mcgill.ecse.grocerymanagementsystem.controller;

import ca.mcgill.ecse.grocerymanagementsystem.model.GroceryManagementSystem;
import ca.mcgill.ecse.grocerymanagementsystem.model.Order;

public class OrderProcessingController {
	public static void checkOut(int orderNumber) {
		//find order
		Order o = findOrderByNumber(orderNumber);
		o.checkout();
		if(o.getHasErrorMsg())
			throw new GroceryStoreException(o.getErrorMsg());
	}

	public static void payForOrder(int orderNumber, boolean usePoints) {
		//find order
		Order o = findOrderByNumber(orderNumber);
		if(usePoints){
			o.usePointsInOrder();
		}
		o.setPricePaid(o.getTotalCost());
		o.placeOrder();
	}

	public static void assignOrderToEmployee(int orderNumber, String employeeUsername) {
		throw new RuntimeException("TODO");
	}

	public static void finishOrderAssembly(int orderNumber) {
		throw new RuntimeException("TODO");
	}

	public static void deliverOrder(int orderNumber) {
		throw new RuntimeException("TODO");
	}

	public static void cancelOrder(int orderNumber) {
		throw new RuntimeException("TODO");
	}

	private static Order findOrderByNumber(int orderNumber) {
		GroceryManagementSystem gms = GroceryManagementSystemController.getGroceryManagementSystem();
		for (Order order : gms.getOrders()) {
			if (order.getOrderNumber() == orderNumber) {
				return order;
			}
		}
		throw new GroceryStoreException("there is no order with number \"" + orderNumber + "\"");
	}
}
