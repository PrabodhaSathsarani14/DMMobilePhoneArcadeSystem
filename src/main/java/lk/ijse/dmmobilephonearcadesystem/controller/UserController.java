package lk.ijse.dmmobilephonearcadesystem.controller;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import lk.ijse.dmmobilephonearcadesystem.db.DBConnection;
import lk.ijse.dmmobilephonearcadesystem.model.User;

public class UserController {
    @FXML
    private Label btnAdd;

    @FXML
    private Label btnClear;

    @FXML
    private Label btnDelete;

    @FXML
    private Label btnSearch;

    @FXML
    private Label btnUpdate;

    @FXML
    private Label btnView;

    @FXML
    private ComboBox<Integer> cmbRoleId;

    @FXML
    private TableColumn<User, String> colEmail;

    @FXML
    private TableColumn<User, String> colFullName;

    @FXML
    private TableColumn<User, Integer> colRoleId;

    @FXML
    private TableColumn<User, Integer> colUserId;

    @FXML
    private TableColumn<User, String> colUsername;

    @FXML
    private TableView<User> tblUser;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtFullName;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private TextField txtUserId;

    @FXML
    private TextField txtUsername;
    //////////////////////////////////////////////////////////////
    
    @FXML
    public void initialize() {
        colUserId.setCellValueFactory(new PropertyValueFactory<>("user_id"));
        colFullName.setCellValueFactory(new PropertyValueFactory<>("full_name"));
        colUsername.setCellValueFactory(new PropertyValueFactory<>("username"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colRoleId.setCellValueFactory(new PropertyValueFactory<>("role_id"));

        loadRoleIds();
        loadTable();
    }
//////////////////////////////////////////////////////////////////////
    private void loadRoleIds() {
        try {
            ResultSet rs = DBConnection.getInstance().getConnection()
                    .createStatement().executeQuery("SELECT role_id FROM Role");

            while (rs.next()) {
                cmbRoleId.getItems().add(rs.getInt("role_id"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
//////////////////////////////////////////////////////////////////////
    @FXML
    void btnAddOnAction(MouseEvent event) {
 String sql = "INSERT INTO User (full_name, username, password, email, role_id) VALUES (?, ?, ?, ?, ?)";

        try {
            PreparedStatement pstm = DBConnection.getInstance().getConnection()
                    .prepareStatement(sql);

            pstm.setString(1, txtFullName.getText());
            pstm.setString(2, txtUsername.getText());
            pstm.setString(3, txtPassword.getText());
            pstm.setString(4, txtEmail.getText());
            pstm.setInt(5, cmbRoleId.getValue());

            pstm.executeUpdate();
            loadTable();
            clearFields();

            new Alert(Alert.AlertType.INFORMATION, "User Added Successfully!").show();

        } catch (SQLException | NullPointerException e) {
            e.printStackTrace();
        }
    }
////////////////////////////////////////////////////////////////////////////
    @FXML
    void btnClearOnAction(MouseEvent event) {
        clearFields();

    }
//////////////////////////////////////////////////////////////////////////
    @FXML
    void btnDeleteOnAction(MouseEvent event) {
  String sql = "DELETE FROM User WHERE user_id=?";

        try {
            PreparedStatement pstm = DBConnection.getInstance().getConnection()
                    .prepareStatement(sql);

            pstm.setInt(1, Integer.parseInt(txtUserId.getText()));
            pstm.executeUpdate();

            loadTable();
            clearFields();

            new Alert(Alert.AlertType.INFORMATION, "User Deleted Successfully!").show();

        } catch (SQLException | NumberFormatException e) {
            e.printStackTrace();
        }
    }
////////////////////////////////////////////////////////////////////////////
    @FXML
    void btnSearchOnAction(MouseEvent event) {
 String sql = "SELECT * FROM User WHERE user_id=?";

        try {
            PreparedStatement pstm = DBConnection.getInstance().getConnection()
                    .prepareStatement(sql);

            pstm.setInt(1, Integer.parseInt(txtUserId.getText()));
            ResultSet rs = pstm.executeQuery();

            if (rs.next()) {
                txtFullName.setText(rs.getString("full_name"));
                txtUsername.setText(rs.getString("username"));
                txtPassword.setText(rs.getString("password"));
                txtEmail.setText(rs.getString("email"));
                cmbRoleId.setValue(rs.getInt("role_id"));
            } else {
                new Alert(Alert.AlertType.WARNING, "User Not Found!").show();
            }

        } catch (SQLException | NumberFormatException e) {
            e.printStackTrace();
        }
    }
////////////////////////////////////////////////////////////////////////////
    @FXML
    void btnUpdateOnAction(MouseEvent event) {
 String sql = "UPDATE User SET full_name=?, username=?, password=?, email=?, role_id=? WHERE user_id=?";

        try {
            PreparedStatement pstm = DBConnection.getInstance().getConnection()
                    .prepareStatement(sql);

            pstm.setString(1, txtFullName.getText());
            pstm.setString(2, txtUsername.getText());
            pstm.setString(3, txtPassword.getText());
            pstm.setString(4, txtEmail.getText());
            pstm.setInt(5, cmbRoleId.getValue());
            pstm.setInt(6, Integer.parseInt(txtUserId.getText()));

            pstm.executeUpdate();
            loadTable();
            clearFields();

            new Alert(Alert.AlertType.INFORMATION, "User Updated Successfully!").show();

        } catch (SQLException | NumberFormatException | NullPointerException e) {
            e.printStackTrace();
        }
    }
////////////////////////////////////////////////////////////////////////////
    @FXML
    void btnViewOnAction(MouseEvent event) {
        loadTable();

    }
      private void clearFields() {
        txtUserId.clear();
        txtFullName.clear();
        txtUsername.clear();
        txtPassword.clear();
        txtEmail.clear();
        cmbRoleId.setValue(null);
        tblUser.getSelectionModel().clearSelection();
    }

    private void loadTable() {
        ObservableList<User> list = FXCollections.observableArrayList();

        String sql = "SELECT * FROM User";

        try {
            ResultSet rs = DBConnection.getInstance().getConnection()
                    .createStatement().executeQuery(sql);

            while (rs.next()) {
                list.add(new User(
                        rs.getInt("user_id"),
                        rs.getString("full_name"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("email"),
                        rs.getInt("role_id")
                ));
            }

            tblUser.setItems(list);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
