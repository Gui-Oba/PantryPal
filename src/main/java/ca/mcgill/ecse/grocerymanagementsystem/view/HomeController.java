/**
 * Sample Skeleton for 'LandingPage.fxml' Controller Class
 */

 package ca.mcgill.ecse.grocerymanagementsystem.view;

 import java.net.URL;
 import java.util.ResourceBundle;

 import javafx.fxml.FXML;
 import javafx.scene.control.ChoiceBox;
 import javafx.scene.control.TextField;
 
 public class HomeController {
 
     @FXML // ResourceBundle that was given to the FXMLLoader
     private ResourceBundle resources;
 
     @FXML // URL location of the FXML file that was given to the FXMLLoader
     private URL location;
 
     @FXML // fx:id="getEnteredPassword"
     private TextField getEnteredPassword; // Value injected by FXMLLoader
 
     @FXML // fx:id="getEnteredUsername"
     private TextField getEnteredUsername; // Value injected by FXMLLoader
 
     @FXML // fx:id="getSelectedRole"
     private ChoiceBox<?> getSelectedRole; // Value injected by FXMLLoader
 
     @FXML // This method is called by the FXMLLoader when initialization is complete
     void initialize() {
         assert getEnteredPassword != null : "fx:id=\"getEnteredPassword\" was not injected: check your FXML file 'LandingPage.fxml'.";
         assert getEnteredUsername != null : "fx:id=\"getEnteredUsername\" was not injected: check your FXML file 'LandingPage.fxml'.";
         assert getSelectedRole != null : "fx:id=\"getSelectedRole\" was not injected: check your FXML file 'LandingPage.fxml'.";
 
     }
 
 }
 