
package lk.ijse.dmmobilephonearcadesystem.controller;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import lk.ijse.dmmobilephonearcadesystem.db.DBConnection;
import lk.ijse.dmmobilephonearcadesystem.model.Role;

public class RoleController {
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
    private TableColumn<Role, String> colDescription;

    @FXML
    private TableColumn<Role, Integer> colRoleId;

    @FXML
    private TableColumn<Role, String> colRoleName;

    @FXML
    private TableView<Role> tblRole;

    @FXML
    private TextArea txtDescription;

    @FXML
    private TextField txtRoleId;

    @FXML
    private TextField txtRoleName;
    
     @FXML
    public void initialize() {
        colRoleId.setCellValueFactory(
                new PropertyValueFactory<>("role_id"));
        colRoleName.setCellValueFactory(
                new PropertyValueFactory<>("role_name"));
        colDescription.setCellValueFactory(
                new PropertyValueFactory<>("description"));

        loadTable();
    }
///////////////////////////////////////////////////////////////////////
    @FXML
    void btnAddOnAction(MouseEvent event) {
    if (txtRoleName.getText().isBlank()) {
    new Alert(Alert.AlertType.WARNING, "Please Enter Role Name!").show();
    return;
}
        String sql = "INSERT INTO Role (role_name, description) VALUES (?, ?)";

        try {
            PreparedStatement pstm = DBConnection.getInstance()
                    .getConnection().prepareStatement(sql);

            pstm.setString(1, txtRoleName.getText());
            pstm.setString(2, txtDescription.getText());

            pstm.executeUpdate();
            loadTable();
            clearFields();

            new Alert(Alert.AlertType.INFORMATION,
                    "Role Added Successfully!").show();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
///////////////////////////////////////////////////////////////////////
    @FXML
    void btnClearOnAction(MouseEvent event) {

     clearFields();
    }

    private void clearFields() {
        txtRoleId.clear();
        txtRoleName.clear();
        txtDescription.clear();
        tblRole.getSelectionModel().clearSelection();
    }
////////////////////////////////////////////////////////////////////////
    @FXML
    void btnDeleteOnAction(MouseEvent event) {
     if (txtRoleId.getText().isBlank()) {
    new Alert(Alert.AlertType.WARNING, "Please Select a Role!").show();
    return;
}
        String sql = "DELETE FROM Role WHERE role_id=?";

        try {
            PreparedStatement pstm = DBConnection.getInstance()
                    .getConnection().prepareStatement(sql);

            pstm.setInt(1, Integer.parseInt(txtRoleId.getText()));
            pstm.executeUpdate();

            loadTable();
            clearFields();

            new Alert(Alert.AlertType.INFORMATION,
                    "Role Deleted Successfully!").show();

        } catch (SQLException | NumberFormatException e) {
            e.printStackTrace();
        }
    }
/////////////////////////////////////////////////////////////////////////
    @FXML
    void btnSearchOnAction(MouseEvent event) {
   String sql = "SELECT * FROM Role WHERE role_id=?";

        try {
            PreparedStatement pstm = DBConnection.getInstance()
                    .getConnection().prepareStatement(sql);

            pstm.setInt(1, Integer.parseInt(txtRoleId.getText()));
            ResultSet rs = pstm.executeQuery();

            if (rs.next()) {
                txtRoleName.setText(rs.getString("role_name"));
                txtDescription.setText(rs.getString("description"));
            } else {
                new Alert(Alert.AlertType.WARNING,
                        "Role Not Found!").show();
            }

        } catch (SQLException | NumberFormatException e) {
            e.printStackTrace();
        }
    }
//////////////////////////////////////////////////////////////////////////
    @FXML
    void btnUpdateOnAction(MouseEvent event) {
   if (txtRoleId.getText().isBlank() || txtRoleName.getText().isBlank()) {
    new Alert(Alert.AlertType.WARNING, "Please Enter Role Details!").show();
    return;
}
        String sql = "UPDATE Role SET role_name=?, description=? WHERE role_id=?";

        try {
            PreparedStatement pstm = DBConnection.getInstance()
                    .getConnection().prepareStatement(sql);

            pstm.setString(1, txtRoleName.getText());
            pstm.setString(2, txtDescription.getText());
            pstm.setInt(3, Integer.parseInt(txtRoleId.getText()));

            pstm.executeUpdate();
            loadTable();
            clearFields();

            new Alert(Alert.AlertType.INFORMATION,
                    "Role Updated Successfully!").show();

        } catch (SQLException | NumberFormatException e) {
            e.printStackTrace();
        }
    }
///////////////////////////////////////////////////////////////////////////
    @FXML
    void btnViewOnAction(MouseEvent event) {
        loadTable();
    }
    
////////////////////////////////////////////////////////////////////////////    
     private void loadTable() {
        ObservableList<Role> list = FXCollections.observableArrayList();

        String sql = "SELECT * FROM Role";

        try {
            ResultSet rs = DBConnection.getInstance()
                    .getConnection().createStatement()
                    .executeQuery(sql);

            while (rs.next()) {
                list.add(new Role(
                        rs.getInt("role_id"),
                        rs.getString("role_name"),
                        rs.getString("description")
                ));
            }

            tblRole.setItems(list);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
