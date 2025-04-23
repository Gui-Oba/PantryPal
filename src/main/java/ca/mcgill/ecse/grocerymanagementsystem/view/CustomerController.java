/**
 * Sample Skeleton for 'Customer.fxml' Controller Class
 */

package ca.mcgill.ecse.grocerymanagementsystem.view;

import ca.mcgill.ecse.grocerymanagementsystem.controller.UserController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;

public class CustomerController {
    @FXML // fx:id="anchorPane"
    private AnchorPane anchorPane; // Value injected by FXMLLoader



    @FXML
    void handleManageOrders(ActionEvent event) {
        System.out.println("Current user: " + UserController.getCurrentUser());
        try {
            System.out.println("handle manage Orders clicked");

            // Try to access current user, catch the error if not signed in
            UserController.getCurrentUser();

            // If no exception, proceed to customer page
            Parent customerView = FXMLLoader.load(getClass().getResource("/views/ListOrders.fxml"));
            AnchorPane parent = (AnchorPane) anchorPane.getParent();
            parent.getChildren().setAll(customerView);
        } catch (Exception e) {
            System.out.println("Redirecting to sign-in required view: " + e.getMessage());
            try {
                Parent notSignedInView = FXMLLoader.load(getClass().getResource("/views/SignInRequired.fxml"));
                AnchorPane parent = (AnchorPane) anchorPane.getParent();
                parent.getChildren().setAll(notSignedInView);
            } catch (Exception inner) {
                inner.printStackTrace();
            }
        }
    }


}
