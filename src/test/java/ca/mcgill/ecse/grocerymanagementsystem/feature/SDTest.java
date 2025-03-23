package ca.mcgill.ecse.grocerymanagementsystem.feature;

import ca.mcgill.ecse.grocerymanagementsystem.model.GroceryManagementSystem;
import ca.mcgill.ecse.grocerymanagementsystem.model.Shipment;
import java.sql.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SDTest {

    public static void main(String[] args) {
        // Initialize the system
        GroceryManagementSystem system = new GroceryManagementSystem();

        // Simulate the "Given" step: Create shipments
        Map<String, Integer> shipmentIdToNumber = new HashMap<>();
        List<Map<String, String>> shipments = List.of(
                Map.of("id", "a", "datePlaced", "NULL"),
                Map.of("id", "b", "datePlaced", "2025-02-24"),
                Map.of("id", "c", "datePlaced", "NULL"),
                Map.of("id", "d", "datePlaced", "2025-02-24")
        );

        for (Map<String, String> row : shipments) {
            String dateStr = row.get("datePlaced");
            Date date = "NULL".equals(dateStr) ? null : Date.valueOf(dateStr);
            Shipment shipment = new Shipment(date, system);
            String id = row.get("id");
            int shipmentNumber = shipment.getShipmentNumber();
            shipmentIdToNumber.put(id, shipmentNumber);

            // Debug statement
            System.out.println("Created shipment: ID=" + id + ", Number=" + shipmentNumber + ", Date=" + date);
        }

        // Verify that the shipment with ID "c" exists
        Integer shipmentNumberC = shipmentIdToNumber.get("c");
        if (shipmentNumberC == null) {
            System.err.println("Shipment with ID 'c' does not exist in the map.");
            return;
        }

        // Retrieve the shipment from the system
        Shipment shipmentC = null;
        for (Shipment shipment : system.getShipments()) {
            if (shipment.getShipmentNumber() == shipmentNumberC) {
                shipmentC = shipment;
                break;
            }
        }

        if (shipmentC == null) {
            System.err.println("Shipment with ID 'c' does not exist in the system.");
        } else {
            System.out.println("Shipment with ID 'c' found: Number=" + shipmentC.getShipmentNumber() + ", Date=" + shipmentC.getDateOrdered());
        }
    }
}