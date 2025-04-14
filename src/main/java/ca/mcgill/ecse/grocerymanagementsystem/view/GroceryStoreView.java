package ca.mcgill.ecse.grocerymanagementsystem.view;

import java.net.URL;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class GroceryStoreView extends Application {
	@Override
	public void start(Stage stage) throws Exception {
		// https://github.com/openjfx/samples/blob/master/HelloFX/Gradle/hellofx/src/main/java/HelloFX.java
		//String message = "Hello there!";
		//Scene scene = new Scene(new StackPane(new Label(message)), 640, 480);

		//URL mainPageUrl = getClass().getResource("/views/MainPage.fxml");
		//TitledPane mainPage = FXMLLoader.load(mainPageUrl);
		URL mainPageUrl = getClass().getResource("/views/LandingPage.fxml");
		Parent mainPage = FXMLLoader.load(mainPageUrl);
		Scene scene = new Scene(mainPage, 640, 480);

		stage.setScene(scene);
		stage.setTitle("Pantry Pal");
		stage.show();
	}
}
