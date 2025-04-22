package ca.mcgill.ecse.grocerymanagementsystem.view;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;

public class ListOrdersController {
    @FXML
    private ChoiceBox<String> deliveryDateChoiceBox;

    @FXML
    public void initialize() {
        deliveryDateChoiceBox.setItems(FXCollections.observableArrayList(
            "0 days", "1 day", "2 days", "3 days"
        ));

        // Optional: Set a default value
        deliveryDateChoiceBox.setValue("0 days");
    }
    
}
