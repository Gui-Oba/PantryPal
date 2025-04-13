/**
 * Sample Skeleton for 'MainPage.fxml' Controller Class
 */

package ca.mcgill.ecse.grocerymanagementsystem.view;

//import com.gluonhq.charm.glisten.control.TextField;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;

public class MainPageController {

    @FXML // ResourceBundle that was given to the FXMLLoader
    private ResourceBundle resources;

    @FXML // URL location of the FXML file that was given to the FXMLLoader
    private URL location;

    //@FXML // fx:id="getUsername"
    //private TextField getUsername; // Value injected by FXMLLoader

    @FXML // fx:id="getValue"
    private ChoiceBox<?> getValue; // Value injected by FXMLLoader

    @FXML // fx:id="signUpUser"
    private Button signUpUser; // Value injected by FXMLLoader

    @FXML // This method is called by the FXMLLoader when initialization is complete
    void initialize() {
        //assert getUsername != null : "fx:id=\"getUsername\" was not injected: check your FXML file 'MainPage.fxml'.";
        assert getValue != null : "fx:id=\"getValue\" was not injected: check your FXML file 'MainPage.fxml'.";
        assert signUpUser != null : "fx:id=\"signUpUser\" was not injected: check your FXML file 'MainPage.fxml'.";

    }

}
