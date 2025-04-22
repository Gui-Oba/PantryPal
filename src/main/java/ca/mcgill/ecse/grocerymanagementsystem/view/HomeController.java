/**
 * Sample Skeleton for 'LandingPage.fxml' Controller Class
 */

 package ca.mcgill.ecse.grocerymanagementsystem.view;

 import ca.mcgill.ecse.grocerymanagementsystem.controller.UserController;
 import javafx.fxml.FXML;
 import javafx.scene.control.Button;
 import javafx.scene.control.TextField;
 
 public class HomeController {
    @FXML
    private Button signUpUser;

    @FXML
    private TextField getUsername;

    @FXML
    private TextField getPassword;

    @FXML
    private javafx.scene.control.Label errorLabel;

    @FXML
    public void initialize() {
        signUpUser.setOnAction(e -> {
            String username = getUsername.getText().trim();
            String password = getPassword.getText().trim();

            // Clear previous error
            errorLabel.setText("");

            if (username.isBlank() || password.isBlank()) {
                errorLabel.setText("Username or password cannot be empty.");
                return;
            }

            try {
                var user = UserController.findUser(username);
                if (UserController.isCustomer(user)) {
                    UserController.setCurrentUser(user);
                    System.out.println("Signed in as customer: " + user.getUsername());
                    // Optional: redirect or update UI after successful login
                } else {
                    errorLabel.setText("This user is not registered as a customer.");
                }
            } catch (Exception ex) {
                errorLabel.setText("No customer found with that username.");
            }
        });
    }
 }
 