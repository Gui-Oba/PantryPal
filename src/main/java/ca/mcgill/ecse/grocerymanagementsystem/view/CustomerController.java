/**
 * Sample Skeleton for 'Customer.fxml' Controller Class
 */

package ca.mcgill.ecse.grocerymanagementsystem.view;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;

public class CustomerController {
    @FXML // fx:id="anchorPane"
    private AnchorPane anchorPane; // Value injected by FXMLLoader

    @FXML
    void handleUpdateCustomerClicked(ActionEvent event) {
        try {
            Parent customerView = FXMLLoader.load(getClass().getResource("/views/UpdateCustomerPage.fxml"));
            AnchorPane parent = (AnchorPane) anchorPane.getParent(); // customerContentPane
            parent.getChildren().setAll(customerView);
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleViewMyOrdersClicked(ActionEvent event) {
        try {
            Parent customerView = FXMLLoader.load(getClass().getResource("/views/ViewMyOrdersPage.fxml"));
            AnchorPane parent = (AnchorPane) anchorPane.getParent(); // customerContentPane
            parent.getChildren().setAll(customerView);
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleManageOrderClicked(ActionEvent event) {
        try {
            Parent orderPageView = FXMLLoader.load(getClass().getResource("/views/OrderPage.fxml"));
            AnchorPane parent = (AnchorPane) anchorPane.getParent(); // customerContentPane
            parent.getChildren().setAll(orderPageView);
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
