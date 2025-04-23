package ca.mcgill.ecse.grocerymanagementsystem.view;

import java.util.List;

import ca.mcgill.ecse.grocerymanagementsystem.controller.OrderController;
import ca.mcgill.ecse.grocerymanagementsystem.controller.transfer.TOOrder;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class ListOrdersController {
    @FXML
    private ChoiceBox<String> deliveryDateChoiceBox;
    @FXML
    private TableView<TOOrder> orderTable;

    @FXML
    private TableColumn<TOOrder, Integer> orderNumberColumn;

    @FXML
    private TableColumn<TOOrder, String> statusColumn;

    @FXML
    private TableColumn<TOOrder, Integer> priceColumn;
    @FXML private Button addOrder;
    @FXML private Button cancelOrderButton;
    @FXML private Button viewOrderButton;
    @FXML private Button checkoutButton;
    @FXML private Button addItemsButton;
    @FXML private Label errorLabel;


    @FXML
    public void initialize() {
        deliveryDateChoiceBox.setItems(FXCollections.observableArrayList(
            "0 days", "1 day", "2 days", "3 days"
        ));

        // set optional value
        deliveryDateChoiceBox.setValue("0 days");

        // Set up how table columns map to TOOrder fields
        orderNumberColumn.setCellValueFactory(new PropertyValueFactory<>("number"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));

        // Get current user's orders
        try {
            List<TOOrder> orders = OrderController.getOrdersForCurrentCustomer();
            orderTable.setItems(FXCollections.observableList(orders));
        } catch (Exception e) {
            System.out.println("Failed to load orders: " + e.getMessage());
        }
    }
    @FXML
    private void handleAddOrder() {
        System.out.println("Add Order clicked");
        // Your logic here
    }
    @FXML
    private void handleCancelOrder() {
        System.out.println("Cancel Order clicked");
        // TODO: implement logic
    }

    @FXML
    private void handleViewOrder() {
        System.out.println("View Order Items clicked");
        // TODO: implement logic
    }

    @FXML
    private void handleAddItems() {
        System.out.println("Add Items to Order clicked");
        // TODO: implement logic
    }

    @FXML
    private void handleCheckout() {
        System.out.println("Checkout clicked");
        // TODO: implement logic
    }
}
