
package lk.ijse.dmmobilephonearcadesystem.controller;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.FileChooser;

public class SettingController {

    @FXML
    private Button btnBackupDatabase;

    @FXML
    private Button btnClear;

    @FXML
    private Button btnUpdate;

    @FXML
    private CheckBox chkShowPassword;

    @FXML
    private ImageView imgProfile;

    @FXML
    private Label lblBackupDescription;

    @FXML
    private Label lblBackupTitle;

    @FXML
    private TextField lblEmail;

    @FXML
    private TextField lblFullName;

    @FXML
    private PasswordField txtConfirmPassword;

    @FXML
    private PasswordField txtCurrentPassword;

    @FXML
    private PasswordField txtNewPassword;

    @FXML
    private TextField txtVisibleConfirmPassword;

    @FXML
    private TextField txtVisibleCurrentPassword;

    @FXML
    private TextField txtVisibleNewPassword;

    @FXML
    public void initialize() {
        setPasswordVisibility(false);
    }

    // Show / Hide Password
    @FXML
    void chkShowPasswordOnAction(ActionEvent event) {

        boolean show = chkShowPassword.isSelected();

        if (show) {
            txtVisibleCurrentPassword.setText(txtCurrentPassword.getText());
            txtVisibleNewPassword.setText(txtNewPassword.getText());
            txtVisibleConfirmPassword.setText(txtConfirmPassword.getText());
        } else {
            txtCurrentPassword.setText(txtVisibleCurrentPassword.getText());
            txtNewPassword.setText(txtVisibleNewPassword.getText());
            txtConfirmPassword.setText(txtVisibleConfirmPassword.getText());
        }

        setPasswordVisibility(show);
    }

    private void setPasswordVisibility(boolean show) {

        txtCurrentPassword.setVisible(!show);
        txtNewPassword.setVisible(!show);
        txtConfirmPassword.setVisible(!show);

        txtVisibleCurrentPassword.setVisible(show);
        txtVisibleNewPassword.setVisible(show);
        txtVisibleConfirmPassword.setVisible(show);

        txtCurrentPassword.setManaged(!show);
        txtNewPassword.setManaged(!show);
        txtConfirmPassword.setManaged(!show);

        txtVisibleCurrentPassword.setManaged(show);
        txtVisibleNewPassword.setManaged(show);
        txtVisibleConfirmPassword.setManaged(show);
    }

    // Clear Password Fields
    @FXML
    void btnClearPasswordOnAction(ActionEvent event) {

        txtCurrentPassword.clear();
        txtNewPassword.clear();
        txtConfirmPassword.clear();

        txtVisibleCurrentPassword.clear();
        txtVisibleNewPassword.clear();
        txtVisibleConfirmPassword.clear();

        chkShowPassword.setSelected(false);
        setPasswordVisibility(false);
    }

    // Update Password Validation
    @FXML
    void btnUpdatePasswordOnAction(ActionEvent event) {

        String current = chkShowPassword.isSelected()
                ? txtVisibleCurrentPassword.getText()
                : txtCurrentPassword.getText();

        String newPass = chkShowPassword.isSelected()
                ? txtVisibleNewPassword.getText()
                : txtNewPassword.getText();

        String confirm = chkShowPassword.isSelected()
                ? txtVisibleConfirmPassword.getText()
                : txtConfirmPassword.getText();

        if (current.isEmpty() || newPass.isEmpty() || confirm.isEmpty()) {
            showAlert(Alert.AlertType.WARNING,
                    "Please fill all password fields!");

        } else if (newPass.length() < 8) {
            showAlert(Alert.AlertType.WARNING,
                    "New password must contain at least 8 characters!");

        } else if (!newPass.equals(confirm)) {
            showAlert(Alert.AlertType.WARNING,
                    "Passwords do not match!");

        } else {
            showAlert(Alert.AlertType.INFORMATION,
                    "Password validation completed. Database update is not connected yet.");
        }
    }

    // Database Backup
    @FXML
    void btnBackupDatabaseOnAction(ActionEvent event) {

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Database Backup");
        alert.setHeaderText("Create Database Backup");
        alert.setContentText("Do you want to backup the database?");

        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {

            FileChooser chooser = new FileChooser();
            chooser.setTitle("Save Database Backup");

            chooser.setInitialFileName("DMMobilePhoneArcadeDB_"
                    + LocalDateTime.now().format(
                            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"))
                    + ".sql");

            chooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter("SQL Files", "*.sql"));

            File file = chooser.showSaveDialog(
                    btnBackupDatabase.getScene().getWindow());

            if (file != null) {
                showAlert(Alert.AlertType.INFORMATION,
                        "Database backup is not connected yet.");
            }
        }
    }

    // Select Profile Image
    @FXML
    void imgProfileOnMouseClicked(MouseEvent event) {

        FileChooser chooser = new FileChooser();
        chooser.setTitle("Select Profile Image");

        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "Image Files", "*.png", "*.jpg", "*.jpeg"));

        File file = chooser.showOpenDialog(
                imgProfile.getScene().getWindow());

        if (file != null) {
            imgProfile.setImage(
                    new Image(file.toURI().toString()));
        }
    }

    // Alert
    private void showAlert(Alert.AlertType type, String message) {

        Alert alert = new Alert(type);
        alert.setTitle("Settings");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
