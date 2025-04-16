/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ca.mcgill.ecse.grocerymanagementsystem.view;

import java.util.ArrayList;
import java.util.List;

import ca.mcgill.ecse.grocerymanagementsystem.controller.GroceryStoreException;
import ca.mcgill.ecse.grocerymanagementsystem.controller.ItemController;
import ca.mcgill.ecse.grocerymanagementsystem.controller.OrderController;
import ca.mcgill.ecse.grocerymanagementsystem.controller.UserController;
import ca.mcgill.ecse.grocerymanagementsystem.controller.transfer.TOItem;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;

public class CheckoutPageController {

    @FXML
    private AnchorPane anchorPane;

    @FXML
    private TableView<ItemRow> itemsTableView;

    @FXML
    private TableColumn<ItemRow, String> selectedItemColumn; // Renamed from itemNameColumn

    @FXML
    private TableColumn<ItemRow, TextField> selectQuantityColumn; // Renamed from quantityInputColumn

    @FXML
    private Button confirmOrderButton;

    @FXML
    private Button backButton;

    @FXML
    private Label errorLabel; // Label to display error messages

    private ObservableList<ItemRow> selectedItems;

    public void setSelectedItems(List<String> items) {
        selectedItems = FXCollections.observableArrayList();
        for (String item : items) {
            selectedItems.add(new ItemRow(item, 1)); // Default quantity is 1
        }
        itemsTableView.setItems(selectedItems); // Populate the TableView
    }

    @FXML
    public void initialize() {
        selectedItemColumn.setCellValueFactory(new PropertyValueFactory<>("itemName")); // Updated column name
        selectQuantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantityInput")); // Updated column name
        errorLabel.setText(""); // Clear error messages on initialization
        errorLabel.setVisible(false);
    }

    @FXML
    void handleConfirmOrder(ActionEvent event) {
        errorLabel.setText(""); // Clear previous error messages
        errorLabel.setVisible(false);

        List<String> orderSummary = new ArrayList<>();
        for (ItemRow row : selectedItems) {
            try {
                int quantity = Integer.parseInt(row.getQuantityInput().getText());
                if (quantity <= 0) {
                    errorLabel.setText("Invalid quantity for item: " + row.getItemName());
                    errorLabel.setVisible(true);
                    return;
                }

                // Use ItemController to fetch the item
                TOItem item = ItemController.getAllItems().stream()
                        .filter(i -> i.getName().equals(row.getItemName()))
                        .findFirst()
                        .orElseThrow(() -> new GroceryStoreException("Item not found in inventory: " + row.getItemName()));

                // Check if the requested quantity exceeds available inventory
                if (quantity > item.getQuantity()) {
                    errorLabel.setText("Insufficient stock for item: " + row.getItemName() + ". Available: " + item.getQuantity());
                    errorLabel.setVisible(true);
                    return;
                }

                orderSummary.add(row.getItemName() + " x" + quantity);
            } catch (NumberFormatException e) {
                errorLabel.setText("Invalid quantity input for item: " + row.getItemName());
                errorLabel.setVisible(true);
                return;
            }
        }

        // Navigate to CustomerCartPage if the order is valid
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/CustomerCartPage.fxml"));
            Parent customerCartView = loader.load();

            // Pass the selected items and customer information to the new controller
            CustomerCartPageController controller = loader.getController();
            controller.setOrderSummary(orderSummary);

            // Fetch customer info and points
            String customerUsername = UserController.getCurrentUser().getUsername();
            int customerPoints = Integer.parseInt(OrderController.getCurrentUserOrderDetails()[1]);
            controller.setCustomerInfo(customerUsername, customerPoints);

            AnchorPane parent = (AnchorPane) anchorPane.getParent();
            parent.getChildren().setAll(customerCartView);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleBack(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/ViewMyOrdersPage.fxml"));
            Parent viewMyOrdersView = loader.load();
            AnchorPane parent = (AnchorPane) anchorPane.getParent();
            parent.getChildren().clear(); // Clear existing children
            parent.getChildren().add(viewMyOrdersView); // Add the new view
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static class ItemRow {
        private final String itemName;
        private final int quantity;
        private final TextField quantityInput;

        public ItemRow(String itemName, int quantity) {
            this.itemName = itemName;
            this.quantity = quantity;
            this.quantityInput = new TextField(String.valueOf(quantity));
        }

        public String getItemName() {
            return itemName;
        }

        public int getQuantity() {
            return quantity;
        }

        public TextField getQuantityInput() {
            return quantityInput;
        }
    }
}
