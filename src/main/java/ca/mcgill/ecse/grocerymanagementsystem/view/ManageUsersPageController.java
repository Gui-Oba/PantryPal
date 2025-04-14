package ca.mcgill.ecse.grocerymanagementsystem.view;

import java.util.List;

import ca.mcgill.ecse.grocerymanagementsystem.controller.UserController;
import ca.mcgill.ecse.grocerymanagementsystem.controller.transfer.TOUser;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;



public class ManageUsersPageController {

    @FXML
    private AnchorPane anchorPane; 
    @FXML
	private TableView<TOUser> userTable;
	@FXML
	private TableColumn<TOUser, String> usernameColumn;
	@FXML
	private TableColumn<TOUser, String> nameColumn;
	@FXML
	private TableColumn<TOUser, String> phoneNumberColumn;
    @FXML
	private TableColumn<TOUser, String> rolesColumn;

    @FXML
	private void initialize() {
		// Explain how the table should populate the cells given a TOUser
        usernameColumn.setCellValueFactory(new PropertyValueFactory<>("username"));
		nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        phoneNumberColumn.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        rolesColumn.setCellValueFactory(new PropertyValueFactory<>("roles"));

        //Handle refresh events
        userTable.addEventHandler(GroceryStoreView.REFRESH, e -> {
            List<TOUser> users = UserController.getAllUsers();
            userTable.setItems(FXCollections.observableList(users));
        });
        GroceryStoreView.registerRefreshableNode(userTable);
	}

    @FXML
    public void handleBackToManager() {
        try {
            Parent managerView = FXMLLoader.load(getClass().getResource("/views/Manager.fxml"));
            AnchorPane parent = (AnchorPane) anchorPane.getParent(); // managerContentPane
            parent.getChildren().setAll(managerView);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}