package ca.mcgill.ecse.grocerymanagementsystem.controller;

import ca.mcgill.ecse.grocerymanagementsystem.model.GroceryManagementSystem;
import ca.mcgill.ecse.grocerymanagementsystem.model.Shipment;

public class ShipmentController {
	public static void createShipment() {
		new Shipment(null, getsys());
		//throw new RuntimeException("TODO");
	}

	public static void deleteShipment(int shipmentNumber) {
		throw new RuntimeException("TODO");
	}

	public static void addItemToShipment(int shipmentNumber, String itemName) {
		throw new RuntimeException("TODO");
	}

	public static void updateQuantityInShipment(int shipmentNumber, String itemName, int newQuantity) {
		throw new RuntimeException("TODO");
	}
	private static GroceryManagementSystem getSys() {
		return GroceryManagementSystemController.getGroceryManagementSystem();
	}
}
