package ca.mcgill.ecse.grocerymanagementsystem.view;

import java.util.List;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.layout.AnchorPane;

public class CustomerCartPageController {

    @FXML
    private AnchorPane anchorPane;

    @FXML
    private ListView<String> orderSummaryListView;

    @FXML
    private TextArea customerInfoTextArea;

    @FXML
    private Button payOrderButton;

    @FXML
    private Button cancelOrderButton;

    private ObservableList<String> orderSummary;

    public void setOrderSummary(List<String> orderSummary) {
        this.orderSummary = FXCollections.observableArrayList(orderSummary);
        orderSummaryListView.setItems(this.orderSummary);
    }

    public void setCustomerInfo(String customerInfo) {
        customerInfoTextArea.setText(customerInfo);
    }

    @FXML
    void handlePayOrder(ActionEvent event) {
        System.out.println("Order paid successfully!");
        // Logic to process payment and finalize the order
    }

    @FXML
    void handleCancelOrder(ActionEvent event) {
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
}
