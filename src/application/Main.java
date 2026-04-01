package application;
	
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;


public class Main extends Application {
	@Override
	public void start(Stage primaryStage) {
		try {
			 // Create an instance of GUIDesign
	        GUIDesign guiDesign = new GUIDesign();

	        
	        
	        // Create a scene and set it to the stage
	        Scene scene = new Scene(guiDesign, 688, 440);
	        primaryStage.setScene(scene);
	        primaryStage.setTitle("Dynamic Programming project #1");
	        primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
