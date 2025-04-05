package ca.mcgill.ecse.grocerymanagementsystem.controller;

import ca.mcgill.ecse.grocerymanagementsystem.model.Employee;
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
			System.out.println("using "+ o.getOrderPlacer().getNumberOfPoints() + " points for this customer!");
			o.usePointsInOrder();
		}
		System.out.println("now the total cost after adding points in controller call is "+o.getTotalCost());
		o.setPricePaid(o.getTotalCost());
		System.out.println("now the total cost after adding points in controller call is "+o.getTotalCost());
		o.placeOrder();
		System.out.println("now the total cost after adding points in controller call is "+o.getTotalCost());
		if(o.getHasErrorMsg())
			throw new GroceryStoreException(o.getErrorMsg());
	}

	public static void assignOrderToEmployee(int orderNumber, String employeeUsername) {
		//find order
		Order o = findOrderByNumber(orderNumber);
		//find employee by username
		Employee e = findEmployeeByUsername(employeeUsername);
		if(o.getStatus() == Order.Status.Placed)
			o.assign(e);
		else
			o.setOrderAssignee(e);
		if(o.getHasErrorMsg())
			throw new GroceryStoreException(o.getErrorMsg());
	}

	public static void finishOrderAssembly(int orderNumber) {
		//find order
		Order o = findOrderByNumber(orderNumber);
		o.assemble();
		if(o.getHasErrorMsg())
			throw new GroceryStoreException(o.getErrorMsg());
	}

	public static void deliverOrder(int orderNumber) {
		//find order
		Order o = findOrderByNumber(orderNumber);
		o.deliver();
		//TODO: check if need to add error, not included in state machine
		//TODO: **need to update statemachine.ump to check if delivery date already passed, then state should change as well** - Rachel R.
	}

	public static void cancelOrder(int orderNumber) {
		//find order
		Order o = findOrderByNumber(orderNumber);
		o.cancel();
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
	private static Employee findEmployeeByUsername(String employeeUsername) {
		GroceryManagementSystem gms = GroceryManagementSystemController.getGroceryManagementSystem();
		for (Employee e : gms.getEmployees()) {
			if (e.getUser().getUsername().equals(employeeUsername)) {
				return e;
			}
		}
		throw new GroceryStoreException("there is no employee with username \"" + employeeUsername + "\"");
	}
}
