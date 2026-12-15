package lk.ijse.dmmobilephonearcadesystem.controller;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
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
import lk.ijse.dmmobilephonearcadesystem.db.DBConnection;
import lk.ijse.dmmobilephonearcadesystem.model.Warranty;

public class WarrantyController {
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
    private ComboBox<Integer> cmbOrderItemId;

    @FXML
    private ComboBox<String> cmbStatus;

    @FXML
    private TableColumn<Warranty, LocalDate> colEndDate;

    @FXML
    private TableColumn<Warranty, Integer> colOrderItemId;

    @FXML
    private TableColumn<Warranty, String> colSerialOrImei;

    @FXML
    private TableColumn<Warranty, LocalDate> colStartDate;

    @FXML
    private TableColumn<Warranty, String> colStatus;

    @FXML
    private TableColumn<Warranty, Integer> colWarrantyId;

    @FXML
    private DatePicker dpEndDate;

    @FXML
    private DatePicker dpStartDate;

    @FXML
    private TableView<Warranty> tblWarranty;

    @FXML
    private TextField txtSerialOrImei;

    @FXML
    private TextField txtWarrantyId;
/////////////////////////////////////////////////////////////////////////////    
    @FXML
    public void initialize() {

        cmbStatus.getItems().addAll("Active", "Expired", "Claimed");

        colWarrantyId.setCellValueFactory(new PropertyValueFactory<>("warranty_id"));
        colOrderItemId.setCellValueFactory(new PropertyValueFactory<>("order_item_id"));
        colSerialOrImei.setCellValueFactory(new PropertyValueFactory<>("serial_or_imei"));
        colStartDate.setCellValueFactory(new PropertyValueFactory<>("start_date"));
        colEndDate.setCellValueFactory(new PropertyValueFactory<>("end_date"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        loadCombo();
        loadTable();
    }

//////////////////////////////////////////////////////////////////////////////
    @FXML
    void btnAddOnAction(ActionEvent event) {
        try {
            String sql = "INSERT INTO Warranty (order_item_id,serial_or_imei,start_date,end_date,status) VALUES (?,?,?,?,?)";
            PreparedStatement p = DBConnection.getInstance().getConnection().prepareStatement(sql);

            p.setInt(1, cmbOrderItemId.getValue());
            p.setString(2, txtSerialOrImei.getText());
            p.setDate(3, Date.valueOf(dpStartDate.getValue()));
            p.setDate(4, Date.valueOf(dpEndDate.getValue()));
            p.setString(5, cmbStatus.getValue());

            p.executeUpdate();

            loadTable();
            btnClearOnAction(event);
            showAlert("Warranty Added Successfully!");

        } catch (Exception e) {
            showAlert("Add Failed!");
            e.printStackTrace();
        }
    }
//////////////////////////////////////////////////////////////////////////////
    @FXML
    void btnClearOnAction(ActionEvent event) {
        txtWarrantyId.clear();
        txtSerialOrImei.clear();
        cmbOrderItemId.setValue(null);
        cmbStatus.setValue(null);
        dpStartDate.setValue(null);
        dpEndDate.setValue(null);
        tblWarranty.getSelectionModel().clearSelection();
    }
//////////////////////////////////////////////////////////////////////////////
    @FXML
    void btnDeleteOnAction(ActionEvent event) {
     try {
            PreparedStatement p = DBConnection.getInstance().getConnection()
                    .prepareStatement("DELETE FROM Warranty WHERE warranty_id=?");

            p.setInt(1, Integer.parseInt(txtWarrantyId.getText()));
            p.executeUpdate();

            loadTable();
            btnClearOnAction(event);
            showAlert("Deleted Successfully!");

        } catch (Exception e) {
            showAlert("Delete Failed!");
            e.printStackTrace();
        }
    }
/////////////////////////////////////////////////////////////////////////////
    @FXML
    void btnSearchOnAction(ActionEvent event) {
     try {
            PreparedStatement p = DBConnection.getInstance().getConnection()
                    .prepareStatement("SELECT * FROM Warranty WHERE warranty_id=?");

            p.setInt(1, Integer.parseInt(txtWarrantyId.getText()));
            ResultSet r = p.executeQuery();

            if (r.next()) {
                cmbOrderItemId.setValue(r.getInt("order_item_id"));
                txtSerialOrImei.setText(r.getString("serial_or_imei"));
                dpStartDate.setValue(r.getDate("start_date").toLocalDate());
                dpEndDate.setValue(r.getDate("end_date").toLocalDate());
                cmbStatus.setValue(r.getString("status"));
            } else {
                showAlert("Warranty Not Found!");
            }

        } catch (Exception e) {
            showAlert("Search Failed!");
            e.printStackTrace();
        }
    }
/////////////////////////////////////////////////////////////////////////////
    @FXML
    void btnUpdateOnAction(ActionEvent event) {
     try {
            String sql = "UPDATE Warranty SET order_item_id=?,serial_or_imei=?,start_date=?,end_date=?,status=? WHERE warranty_id=?";
            PreparedStatement p = DBConnection.getInstance().getConnection().prepareStatement(sql);

            p.setInt(1, cmbOrderItemId.getValue());
            p.setString(2, txtSerialOrImei.getText());
            p.setDate(3, Date.valueOf(dpStartDate.getValue()));
            p.setDate(4, Date.valueOf(dpEndDate.getValue()));
            p.setString(5, cmbStatus.getValue());
            p.setInt(6, Integer.parseInt(txtWarrantyId.getText()));

            p.executeUpdate();

            loadTable();
            showAlert("Updated Successfully!");

        } catch (Exception e) {
            showAlert("Update Failed!");
            e.printStackTrace();
        }
    }
/////////////////////////////////////////////////////////////////////////////
    @FXML
    void btnViewOnAction(ActionEvent event) {
       loadTable();

    }
    private void loadTable() {
        ObservableList<Warranty> list = FXCollections.observableArrayList();

        try {
            ResultSet r = DBConnection.getInstance().getConnection()
                    .createStatement().executeQuery("SELECT * FROM Warranty");

            while (r.next()) {
                list.add(new Warranty(
                        r.getInt("warranty_id"),
                        r.getInt("order_item_id"),
                        r.getString("serial_or_imei"),
                        r.getDate("start_date").toLocalDate(),
                        r.getDate("end_date").toLocalDate(),
                        r.getString("status")
                ));
            }

            tblWarranty.setItems(list);

        } catch (Exception e) {
            showAlert("Table Load Failed!");
            e.printStackTrace();
        }
    }
    
    /////////////////////////////////////////////////////////////////////////
    private void loadCombo() {
        try {
            ResultSet r = DBConnection.getInstance().getConnection()
                    .createStatement().executeQuery("SELECT order_item_id FROM SaleItem");

            while (r.next()) {
                cmbOrderItemId.getItems().add(r.getInt("order_item_id"));
            }

        } catch (Exception e) {
            showAlert("Order Item ID Load Failed!");
            e.printStackTrace();
        }
    }
    
    //////////////////////////////////////////////////////////////////////////
    private void showAlert(String msg) {
        new Alert(Alert.AlertType.INFORMATION, msg).show();
    }    
}
