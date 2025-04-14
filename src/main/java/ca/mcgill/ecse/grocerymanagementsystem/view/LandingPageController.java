
package ca.mcgill.ecse.grocerymanagementsystem.view;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;

public class LandingPageController {
    @FXML 
    private AnchorPane managerContentPane;

    @FXML
    //sets the initial page of the manager tab to be the Manager.fxml file
    //the anchorPane managerContentPane is set to this anchorPane, and this is done
    //so that when the user clicks on a button, the anchor page can be switched to 
    //its corresponding page, such as ManageInventoryPage (check ManagerController to see how these anchor pages are updated when
    //different buttons are clicked)
    public void initialize() {
        try {
            Parent managerView = FXMLLoader.load(getClass().getResource("/views/Manager.fxml"));
            managerContentPane.getChildren().setAll(managerView);
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
