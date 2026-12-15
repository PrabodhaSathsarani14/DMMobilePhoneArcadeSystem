package lk.ijse.dmmobilephonearcadesystem.controller;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import lk.ijse.dmmobilephonearcadesystem.db.DBConnection;
import lk.ijse.dmmobilephonearcadesystem.model.SIMReload;

public class SIMReloardController {
  @FXML
    private Button btnAdd;

    @FXML
    private Button btnClear;

    @FXML
    private Button btnDelete;

    @FXML
    private Button btnSearch;

    @FXML
    private Button btnUpdate;

    @FXML
    private Button btnView;

    @FXML
    private ComboBox<String> cmbProviderName;

    @FXML
    private ComboBox<String> cmbTxnType;

    @FXML
    private ComboBox<Integer> cmbUserId;

    @FXML
    private TableColumn<SIMReload, Double> colAmount;

    @FXML
    private TableColumn<SIMReload, String> colProviderName;

    @FXML
    private TableColumn<SIMReload, LocalDateTime> colTxnDate;

    @FXML
    private TableColumn<SIMReload, Integer> colTxnId;

    @FXML
    private TableColumn<SIMReload, String> colTxnType;

    @FXML
    private TableColumn<SIMReload, Integer> colUserId;

    @FXML
    private DatePicker dpTxnDate;

    @FXML
    private TableView<SIMReload> tblSIMReload;

    @FXML
    private TextField txtAmount;

    @FXML
    private TextField txtTxnId;

    

    @FXML
    public void initialize() {
        cmbProviderName.getItems().addAll("Dialog", "Hutch", "Mobitel");
        cmbTxnType.getItems().addAll("Reload", "SIM");

        colTxnId.setCellValueFactory(new PropertyValueFactory<>("txn_id"));
        colProviderName.setCellValueFactory(new PropertyValueFactory<>("provider_name"));
        colTxnType.setCellValueFactory(new PropertyValueFactory<>("txn_type"));
        colAmount.setCellValueFactory(new PropertyValueFactory<>("amount"));
        colTxnDate.setCellValueFactory(new PropertyValueFactory<>("txn_date"));
        colUserId.setCellValueFactory(new PropertyValueFactory<>("user_id"));

        loadCombo();
        loadTable();
    }
//////////////////////////////////////////////////////////////////
    @FXML
    void btnAddOnAction(ActionEvent event) {
 try {
            String sql = "INSERT INTO SIMReload (provider_name,txn_type,amount,txn_date,user_id) VALUES (?,?,?,?,?)";
            PreparedStatement p = DBConnection.getInstance().getConnection().prepareStatement(sql);

            p.setString(1, cmbProviderName.getValue());
            p.setString(2, cmbTxnType.getValue());
            p.setDouble(3, Double.parseDouble(txtAmount.getText()));
            p.setTimestamp(4, Timestamp.valueOf(dpTxnDate.getValue().atStartOfDay()));
            p.setInt(5, cmbUserId.getValue());

            p.executeUpdate();
            loadTable();
            btnClearOnAction(event);
            showAlert("SIM Reload Added Successfully!");

        } catch (Exception e) {
            showAlert("Add Failed!");
        }
    }
///////////////////////////////////////////////////////////////////////
    @FXML
    void btnClearOnAction(ActionEvent event) {
        txtTxnId.clear();
        txtAmount.clear();
        cmbProviderName.setValue(null);
        cmbTxnType.setValue(null);
        cmbUserId.setValue(null);
        dpTxnDate.setValue(null);
        tblSIMReload.getSelectionModel().clearSelection();
    }
/////////////////////////////////////////////////////////////////////
    @FXML
    void btnDeleteOnAction(ActionEvent event) {
      try {
            PreparedStatement p = DBConnection.getInstance().getConnection()
                    .prepareStatement("DELETE FROM SIMReload WHERE txn_id=?");

            p.setInt(1, Integer.parseInt(txtTxnId.getText()));
            p.executeUpdate();

            loadTable();
            btnClearOnAction(event);
            showAlert("Deleted Successfully!");

        } catch (Exception e) {
            showAlert("Delete Failed!");
        }
    }
////////////////////////////////////////////////////////////////////////
    @FXML
    void btnSearchOnAction(ActionEvent event) {
       try {
            PreparedStatement p = DBConnection.getInstance().getConnection()
                    .prepareStatement("SELECT * FROM SIMReload WHERE txn_id=?");

            p.setInt(1, Integer.parseInt(txtTxnId.getText()));
            ResultSet r = p.executeQuery();

            if (r.next()) {
                cmbProviderName.setValue(r.getString("provider_name"));
                cmbTxnType.setValue(r.getString("txn_type"));
                txtAmount.setText(r.getString("amount"));
                dpTxnDate.setValue(r.getTimestamp("txn_date").toLocalDateTime().toLocalDate());
                cmbUserId.setValue(r.getInt("user_id"));
            } else {
                showAlert("SIM Reload Not Found!");
            }

        } catch (Exception e) {
            showAlert("Search Failed!");
        }
    }
///////////////////////////////////////////////////////////////////////////
    @FXML
    void btnUpdateOnAction(ActionEvent event) {
       try {
            String sql = "UPDATE SIMReload SET provider_name=?,txn_type=?,amount=?,txn_date=?,user_id=? WHERE txn_id=?";
            PreparedStatement p = DBConnection.getInstance().getConnection().prepareStatement(sql);

            p.setString(1, cmbProviderName.getValue());
            p.setString(2, cmbTxnType.getValue());
            p.setDouble(3, Double.parseDouble(txtAmount.getText()));
            p.setTimestamp(4, Timestamp.valueOf(dpTxnDate.getValue().atStartOfDay()));
            p.setInt(5, cmbUserId.getValue());
            p.setInt(6, Integer.parseInt(txtTxnId.getText()));

            p.executeUpdate();
            loadTable();
            showAlert("Updated Successfully!");

        } catch (Exception e) {
            showAlert("Update Failed!");
        }
    }
/////////////////////////////////////////////////////////////////////
    @FXML
    void btnViewOnAction(ActionEvent event) {
        loadTable();

    } 
     private void loadTable() {
        ObservableList<SIMReload> list = FXCollections.observableArrayList();

        try {
            ResultSet r = DBConnection.getInstance().getConnection()
                    .createStatement().executeQuery("SELECT * FROM SIMReload");

            while (r.next()) {
                list.add(new SIMReload(
                        r.getInt("txn_id"),
                        r.getString("provider_name"),
                        r.getString("txn_type"),
                        r.getDouble("amount"),
                        r.getTimestamp("txn_date").toLocalDateTime(),
                        r.getInt("user_id")
                ));
            }

            tblSIMReload.setItems(list);

        } catch (Exception e) {
            showAlert("Table Load Failed!");
        }
    }

    private void loadCombo() {
        try {
            ResultSet r = DBConnection.getInstance().getConnection()
                    .createStatement().executeQuery("SELECT user_id FROM User");

            while (r.next()) {
                cmbUserId.getItems().add(r.getInt("user_id"));
            }

        } catch (Exception e) {
            showAlert("User ID Load Failed!");
        }
    }

    private void showAlert(String msg) {
        new Alert(Alert.AlertType.INFORMATION, msg).show();
    }
}
