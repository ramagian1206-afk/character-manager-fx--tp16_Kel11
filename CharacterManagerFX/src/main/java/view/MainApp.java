
package view;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/CharacterView.fxml")
        );

        Parent root = loader.load();

        Scene scene = new Scene(root, 900, 650);

        scene.getStylesheets().add(
                getClass().getResource("/style.css").toExternalForm()
        );

        primaryStage.setTitle("RPG Character Manager - TP19");
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(750);
        primaryStage.setMinHeight(550);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
