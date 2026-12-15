package lk.ijse.dmmobilephonearcadesystem;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class DMMobilePhoneArcadeSystem extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        Parent root = FXMLLoader.load(
                getClass().getResource("/view/LoginView.fxml")
        );

        Scene scene = new Scene(root);

        stage.setTitle("DM Mobile Phone Arcade Management System");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}