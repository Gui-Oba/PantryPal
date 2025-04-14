
package ca.mcgill.ecse.grocerymanagementsystem.view;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;

public class LandingPageController {
    @FXML 
    private AnchorPane managerContentPane;

    @FXML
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
