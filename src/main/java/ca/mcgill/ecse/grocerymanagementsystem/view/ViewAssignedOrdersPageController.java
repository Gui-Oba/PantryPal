package ca.mcgill.ecse.grocerymanagementsystem.view;

import java.util.List;

import ca.mcgill.ecse.grocerymanagementsystem.controller.GroceryStoreException;
import ca.mcgill.ecse.grocerymanagementsystem.controller.OrderController;
import ca.mcgill.ecse.grocerymanagementsystem.controller.OrderProcessingController;
import ca.mcgill.ecse.grocerymanagementsystem.controller.UserController;
import ca.mcgill.ecse.grocerymanagementsystem.controller.transfer.TOOrder;
import ca.mcgill.ecse.grocerymanagementsystem.model.Order;
import ca.mcgill.ecse.grocerymanagementsystem.model.Employee;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.AnchorPane;

public class ViewAssignedOrdersPageController {

    @FXML
    private AnchorPane anchorPane;
    @FXML
    private TableView<TOOrder> ordersTable;
    @FXML
    private TableColumn<ItemRow, Integer> costColumn;
    @FXML
    private TableColumn<ItemRow, String> deadlineColumn;
    @FXML
    private TableColumn<ItemRow, String> assigneeColumn;
    @FXML
    private TableColumn<ItemRow, String> customerColumn;
    @FXML
    private TableColumn<ItemRow, Integer> numberColumn;
    @FXML
    private TableColumn<ItemRow, String> statusColumn;

    private ObservableList<ItemRow> items;

    @FXML
    private javafx.scene.control.TextField nameField;
    @FXML
    private javafx.scene.control.Button findButton;
    @FXML
    private javafx.scene.control.Button assembleButton;
    @FXML
    private javafx.scene.control.Button deliverButton;
    @FXML
    private javafx.scene.control.Label errorLabel;
    @FXML
    private javafx.scene.control.Label messageLabel;

    private Employee currentEmployee; // Store the current customer identifier

    //private List<String> selectedItemsForOrder = new ArrayList<>(); // List to store selected items

    @FXML
    public void initialize() {
        // Initialize the table columns
        numberColumn.setCellValueFactory(data -> data.getValue().numberProperty().asObject());
        costColumn.setCellValueFactory(data -> data.getValue().costProperty().asObject());
        deadlineColumn.setCellValueFactory(data -> data.getValue().deadlineProperty());
        assigneeColumn.setCellValueFactory(data -> data.getValue().assigneeProperty());
        customerColumn.setCellValueFactory(data -> data.getValue().customerProperty());
        statusColumn.setCellValueFactory(data -> data.getValue().statusProperty());


        // Set the checkbox column to use CheckBoxTableCell and allow user interaction
        // addToOrderColumn.setCellFactory(column -> {
        //     CheckBoxTableCell<ItemRow, Boolean> cell = new CheckBoxTableCell<>();
        //     cell.setEditable(true); // Enable editing
        //     return cell;
        // });

        ordersTable.setEditable(true); // Enable table editing
        //addToOrderColumn.setEditable(true); // Enable editing for the checkbox column


        // Load data into the table
        //loadItems();
        //tableView.setItems(items);

        // Add a button or trigger to save the selected items
        // Example: Add a "Save Order" button in the FXML and link it to handleSaveOrder
    }

    @FXML
    public void handleFind(){
        String username = nameField.getText();
        errorLabel.setVisible(false);
        errorLabel.setText("");
        messageLabel.setText("");
        messageLabel.setVisible(false);
        ordersTable.setVisible(false);

        try {

            if (username == null) {
                throw new IllegalArgumentException("Please fill in username of employee");
            }

            // Call the controller method to update the employee
            currentEmployee = UserController.findEmployee(username);

            if (currentEmployee == null) {
                throw new IllegalArgumentException("Employee not found.");
            }
            else {
                messageLabel.setText(currentEmployee.getUser().getUsername() + " found. Here are their assigned orders:\n");

                //messageLabel.setText("Please update the employee details.");
                messageLabel.setVisible(true);
                loadItems();
                

                ordersTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
                    assembleButton.setVisible(newSel != null);
                });
                ordersTable.setVisible(true);
            }

        } 
        catch (Exception e) {
            errorLabel.setText(e.getMessage());
            errorLabel.setVisible(true);
        }
    }

    @FXML
    public void handleAssemble() {
        TOOrder selected = ordersTable.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        try {
            OrderProcessingController.finishOrderAssembly(selected.getNumber());;
            errorLabel.setVisible(false);
            deliverButton.setVisible(true);
        } catch (GroceryStoreException e) {
            errorLabel.setText(e.getMessage());
            errorLabel.setVisible(true);
        }
    }

    @FXML
    public void handleDeliver() {
        TOOrder selected = ordersTable.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        try {
            OrderProcessingController.deliverOrder(selected.getNumber());;
            errorLabel.setVisible(false);
        } catch (GroceryStoreException e) {
            errorLabel.setText(e.getMessage());
            errorLabel.setVisible(true);
        }
    }

    private void loadItems() {
        if (currentEmployee == null) {
            System.err.println("Error: No customer is currently logged in.");
            return;
        }

        // Fetch all items as transferable objects
        List<TOOrder> allOrders = OrderController.getEmployeeOrders(currentEmployee.getUser().getUsername());
        items = FXCollections.observableArrayList();

        for (TOOrder order : allOrders) {

            // Add the item to the observable list
            items.add(new ItemRow(order.getNumber(), order.getPrice(), String.valueOf(order.getDeadline()), 
                    order.getEmployee(), order.getCustomer(), String.valueOf(order.getStatus())));
        }
        ordersTable.setItems(FXCollections.observableList(allOrders));
    }


    @FXML
    void handleBackToEmployee(ActionEvent event) {
        try {
            Parent employeeView = FXMLLoader.load(getClass().getResource("/views/Employee.fxml"));
            AnchorPane parent = (AnchorPane) anchorPane.getParent();
            parent.getChildren().setAll(employeeView);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // Inner class to represent a row in the table
    public static class ItemRow {

        private final SimpleIntegerProperty number;
        private final SimpleIntegerProperty cost;
        private final SimpleStringProperty deadline;
        private final SimpleStringProperty assignee;
        private final SimpleStringProperty customer;
        private final SimpleStringProperty status;


        public ItemRow(int number, int cost, String deadline, String assignee, String customer, String status) {
            this.number = new SimpleIntegerProperty(number);
            this.cost = new SimpleIntegerProperty(cost);
            this.deadline = new SimpleStringProperty(deadline);
            this.assignee = new SimpleStringProperty(assignee);
            this.customer = new SimpleStringProperty(customer);
            this.status = new SimpleStringProperty(status);
        }

        public SimpleIntegerProperty numberProperty() {
            return number;
        }

        public SimpleIntegerProperty costProperty() {
            return cost;
        }
        public SimpleStringProperty deadlineProperty() {
            return deadline;
        }

        public SimpleStringProperty assigneeProperty() {
            return assignee;
        }

        public SimpleStringProperty customerProperty() {
            return customer;
        }

        public SimpleStringProperty statusProperty() {
            return status;
        }
    }
}
