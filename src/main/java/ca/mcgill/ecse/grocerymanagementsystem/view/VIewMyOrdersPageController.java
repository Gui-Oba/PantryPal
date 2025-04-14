package ca.mcgill.ecse.grocerymanagementsystem.view;

import java.util.List;

import ca.mcgill.ecse.grocerymanagementsystem.controller.GroceryManagementSystemController;
import ca.mcgill.ecse.grocerymanagementsystem.controller.ItemController;
import ca.mcgill.ecse.grocerymanagementsystem.controller.OrderController;
import ca.mcgill.ecse.grocerymanagementsystem.controller.transfer.TOItem;
import ca.mcgill.ecse.grocerymanagementsystem.model.Customer;
import ca.mcgill.ecse.grocerymanagementsystem.model.GroceryManagementSystem;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.layout.AnchorPane;

public class VIewMyOrdersPageController {

    @FXML
    private AnchorPane anchorPane;

    @FXML
    private TableView<ItemRow> tableView;

    @FXML
    private TableColumn<ItemRow, String> itemColumn;

    @FXML
    private TableColumn<ItemRow, String> quantityColumn;

    @FXML
    private TableColumn<ItemRow, String> previouslyOrderedColumn;

    @FXML
    private TableColumn<ItemRow, Boolean> addToOrderColumn;

    private ObservableList<ItemRow> items;

    @FXML
    public void initialize() {
        // Initialize the table columns
        itemColumn.setCellValueFactory(data -> data.getValue().itemProperty());
        quantityColumn.setCellValueFactory(data -> data.getValue().quantityProperty());
        previouslyOrderedColumn.setCellValueFactory(data -> data.getValue().previouslyOrderedProperty());
        addToOrderColumn.setCellValueFactory(data -> data.getValue().addToOrderProperty());

        // Set the checkbox column to use CheckBoxTableCell
        addToOrderColumn.setCellFactory(CheckBoxTableCell.forTableColumn(addToOrderColumn));

        // Load data into the table
        loadItems();
        tableView.setItems(items);
    }

    private void loadItems() {
        // Fetch the current customer and their orders
        GroceryManagementSystem gms = GroceryManagementSystemController.getGroceryManagementSystem();
        Customer currentCustomer = gms.getCustomers().get(0); // Replace with actual logic to get the logged-in customer

        // Fetch all items and determine if they were previously ordered
        String customerUsername = currentCustomer.getUser().getUsername();
        List<TOItem> allItems = ItemController.getAllItems(); // Use TOItem instead of Item
        items = FXCollections.observableArrayList();
        for (TOItem item : allItems) {
            // Check if the customer has previously ordered the item
            boolean previouslyOrdered = OrderController.hasCustomerOrderedItem(customerUsername, item.getName());

            // Add the item to the observable list
            items.add(new ItemRow(item.getName(), String.valueOf(item.getQuantity()), previouslyOrdered ? "Yes" : "No", false));
        }
    }

    @FXML
    void handleBackToCustomer(ActionEvent event) {
        try {
            Parent customerView = FXMLLoader.load(getClass().getResource("/views/Customer.fxml"));
            AnchorPane parent = (AnchorPane) anchorPane.getParent();
            parent.getChildren().setAll(customerView);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Inner class to represent a row in the table
    public static class ItemRow {
        private final SimpleStringProperty item;
        private final SimpleStringProperty quantity;
        private final SimpleStringProperty previouslyOrdered;
        private final SimpleBooleanProperty addToOrder;

        public ItemRow(String item, String quantity, String previouslyOrdered, boolean addToOrder) {
            this.item = new SimpleStringProperty(item);
            this.quantity = new SimpleStringProperty(quantity);
            this.previouslyOrdered = new SimpleStringProperty(previouslyOrdered);
            this.addToOrder = new SimpleBooleanProperty(addToOrder);
        }

        public SimpleStringProperty itemProperty() {
            return item;
        }

        public SimpleStringProperty quantityProperty() {
            return quantity;
        }

        public SimpleStringProperty previouslyOrderedProperty() {
            return previouslyOrdered;
        }

        public SimpleBooleanProperty addToOrderProperty() {
            return addToOrder;
        }
    }
}
