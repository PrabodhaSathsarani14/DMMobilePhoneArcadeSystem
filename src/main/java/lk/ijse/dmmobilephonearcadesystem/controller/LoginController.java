package lk.ijse.dmmobilephonearcadesystem.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.io.IOException;
import lk.ijse.dmmobilephonearcadesystem.db.DBConnection;

public class LoginController {

    @FXML
    private Button btnLogin;

    @FXML
    private CheckBox clickShowPassword;

    @FXML
    private Hyperlink linkForgotPassword;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private TextField txtUsername;

     @FXML
    private TextField txtVisiblePassword;

   
@FXML
void btnLoginOnAction(ActionEvent event) {

    String username = txtUsername.getText().trim();
    String password = clickShowPassword.isSelected()
            ? txtVisiblePassword.getText()
            : txtPassword.getText();

    if (username.isEmpty() || password.isEmpty()) {
        new Alert(Alert.AlertType.WARNING,
                "Please enter username and password!").showAndWait();
        return;
    }

    try {
        String sql = "SELECT user_id FROM User WHERE username=? AND password=?";

        PreparedStatement p = DBConnection.getInstance()
                .getConnection().prepareStatement(sql);

        p.setString(1, username);
        p.setString(2, password);

        ResultSet r = p.executeQuery();

        if (r.next()) {
            Parent root = FXMLLoader.load(
                    getClass().getResource("/view/DashboardView.fxml"));

            Stage stage = (Stage) btnLogin.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("DM Mobile Phone Arcade - Dashboard");
            stage.show();

        } else {
            new Alert(Alert.AlertType.ERROR,
                    "Invalid username or password!").showAndWait();
        }

    } catch (Exception e) {
        e.printStackTrace();
        new Alert(Alert.AlertType.ERROR, "Login Failed!").showAndWait();
    }
}


   @FXML
   public void initialize() {
    txtVisiblePassword.setVisible(false);
    txtVisiblePassword.setManaged(false);
}
    @FXML
    void clickShowPasswordOnAction(ActionEvent event) {
    
     if (clickShowPassword.isSelected()) {
        txtVisiblePassword.setText(txtPassword.getText());

        txtVisiblePassword.setVisible(true);
        txtVisiblePassword.setManaged(true);

        txtPassword.setVisible(false);
        txtPassword.setManaged(false);

    } else {
        txtPassword.setText(txtVisiblePassword.getText());

        txtPassword.setVisible(true);
        txtPassword.setManaged(true);

        txtVisiblePassword.setVisible(false);
        txtVisiblePassword.setManaged(false);
    }
    }

    @FXML
    void linkForgotPasswordOnAction(ActionEvent event) {

    }
}