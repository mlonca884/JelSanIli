package hr.algebra.jelsanili;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;


public class ParkApp extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/parkovi.fxml"));
        Scene scene = new Scene(root, 600, 400);

        stage.setTitle("Pregled parkova");
        stage.setScene(scene);
        stage.show();
    }
}
