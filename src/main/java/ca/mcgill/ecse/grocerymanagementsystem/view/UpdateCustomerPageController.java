/**
 * Sample Skeleton for 'UpdateCustomerPage.fxml' Controller Class
 */

package ca.mcgill.ecse.grocerymanagementsystem.view;

//import java.net.URL;
//import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;

public class UpdateCustomerPageController {
    @FXML // fx:id="anchorPane"
    private AnchorPane anchorPane; // Value injected by FXMLLoader

    @FXML
    void handleBackToCustomer(ActionEvent event) {
        try {
            Parent customerView = FXMLLoader.load(getClass().getResource("/views/Customer.fxml"));
            AnchorPane parent = (AnchorPane) anchorPane.getParent(); // customerContentPane
            parent.getChildren().setAll(customerView);
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
