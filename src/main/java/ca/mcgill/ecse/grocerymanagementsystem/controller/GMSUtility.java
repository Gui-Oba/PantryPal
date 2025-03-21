package ca.mcgill.ecse.grocerymanagementsystem.Controller;

import ca.mcgill.ecse.grocerymanagementsystem.GroceryManagementSystem;

// Helper class to ensure null pointer of grocery management system is avoided
public class GMSUtility {
	private static GroceryManagementSystem gmsInstance;

	// Private constructor to avoid instantiation
	private GMSUtility() {}

	// Public method to get or initialize the instance
	public static GroceryManagementSystem getGMS() {
		// Ensure instance is initialized
		if (gmsInstance == null) {
			gmsInstance = GroceryManagementSystem.getInstance();
		}
		return gmsInstance;
	}

	// Setter may be usful for testing later on
	public static void setGMS(GroceryManagementSystem gms) {
		gmsInstance = gms;
	}

}
