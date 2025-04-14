package ca.mcgill.ecse.grocerymanagementsystem.view;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;

public class ManagerController{
    @FXML 
    private AnchorPane anchorPane;

    @FXML
    public void handleManageInventoryItemsClicked() {
        System.out.println("TODO: manage inv items");
        try {
            Parent inventoryView = FXMLLoader.load(getClass().getResource("/views/ManageInventoryPage.fxml"));
            AnchorPane parent = (AnchorPane) anchorPane.getParent(); // managerContentPane
            parent.getChildren().setAll(inventoryView);
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void handleManageOrdersClicked() {
        System.out.println("TODO: manage orders");
    }
    public void handleManageShipmentsClicked() {
        System.out.println("TODO: manage shipments");
    }
    public void handleManageUsersClicked() {
        System.out.println("TODO: manage users");
    }
}
