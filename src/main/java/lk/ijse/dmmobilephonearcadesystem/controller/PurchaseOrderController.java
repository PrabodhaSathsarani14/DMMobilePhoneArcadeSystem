package lk.ijse.dmmobilephonearcadesystem.controller;

import java.io.IOException;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import lk.ijse.dmmobilephonearcadesystem.db.DBConnection;
import lk.ijse.dmmobilephonearcadesystem.model.PurchaseOrder;

public class PurchaseOrderController {
  @FXML
    private Button btnAdd;

    @FXML
    private Button btnClear;

    @FXML
    private Button btnDelete;

    @FXML
    private Button btnSearch;

    @FXML
    private Button btnManageItems;

    @FXML
    private Button btnUpdate;

    @FXML
    private Button btnView;

    @FXML
    private ComboBox<String> cmbStatus;

    @FXML
    private ComboBox<Integer> cmbSupplierId;

    @FXML
    private TableColumn<PurchaseOrder, LocalDate> colOrderDate;

    @FXML
    private TableColumn<PurchaseOrder, Integer> colPoId;

    @FXML
    private TableColumn<PurchaseOrder, String> colStatus;

    @FXML
    private TableColumn<PurchaseOrder, Integer> colSupplierId;

    @FXML
    private TableColumn<PurchaseOrder, Double> colTotalAmount;

    @FXML
    private DatePicker dpOrderDate;

    @FXML
    private TableView<PurchaseOrder> tblPurchaseOrder;

    @FXML
    private TextField txtPoId;

    @FXML
    private TextField txtTotalAmount;
    
     @FXML
    public void initialize() {
        colPoId.setCellValueFactory(new PropertyValueFactory<>("po_id"));
        colSupplierId.setCellValueFactory(new PropertyValueFactory<>("supplier_id"));
        colOrderDate.setCellValueFactory(new PropertyValueFactory<>("order_date"));
        colTotalAmount.setCellValueFactory(new PropertyValueFactory<>("total_amount"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        cmbStatus.getItems().addAll("Pending", "Approved", "Received", "Cancelled");
        loadSupplierIds();
        loadTable();
    }

    private void loadSupplierIds() {
        try {
            ResultSet r = DBConnection.getInstance().getConnection()
                    .createStatement().executeQuery("SELECT supplier_id FROM Supplier");
            while (r.next()) cmbSupplierId.getItems().add(r.getInt(1));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

///////////////////////////////////////////////////////////////////////////////
    @FXML
    void btnAddOnAction(ActionEvent event) {
     try {
            String sql = "INSERT INTO PurchaseOrder (supplier_id,order_date,total_amount,status) VALUES (?,?,?,?)";
            PreparedStatement p = DBConnection.getInstance().getConnection().prepareStatement(sql);
            p.setInt(1, cmbSupplierId.getValue());
            p.setDate(2, Date.valueOf(dpOrderDate.getValue()));
            p.setDouble(3, Double.parseDouble(txtTotalAmount.getText()));
            p.setString(4, cmbStatus.getValue());
            p.executeUpdate();
            showAlert("Added Successfully!");
            loadTable();
            btnClearOnAction(event);
        } catch (Exception e) {
            showAlert("Add Failed!");
        }
    }
//////////////////////////////////////////////////////////////////////////////
    @FXML
    void btnClearOnAction(ActionEvent event) {
        txtPoId.clear();
        txtTotalAmount.clear();
        cmbSupplierId.setValue(null);
        cmbStatus.setValue(null);
        dpOrderDate.setValue(null);
        tblPurchaseOrder.getSelectionModel().clearSelection();
    }
///////////////////////////////////////////////////////////////////////////////
    @FXML
    void btnDeleteOnAction(ActionEvent event) {
      try {
            PreparedStatement p = DBConnection.getInstance().getConnection()
                    .prepareStatement("DELETE FROM PurchaseOrder WHERE po_id=?");
            p.setInt(1, Integer.parseInt(txtPoId.getText()));
            p.executeUpdate();
            showAlert("Deleted Successfully!");
            loadTable();
            btnClearOnAction(event);
        } catch (Exception e) {
            showAlert("Delete Failed!");
        }
    }
//////////////////////////////////////////////////////////////////////////////
   @FXML
   void btnSearchOnAction(ActionEvent event) {

    if (txtPoId.getText().isBlank()) {
        showAlert("Please enter Purchase Order ID!");
        return;
    }

    try {
        String sql = "SELECT * FROM PurchaseOrder WHERE po_id=?";

        PreparedStatement p = DBConnection.getInstance()
                .getConnection().prepareStatement(sql);

        p.setInt(1, Integer.parseInt(txtPoId.getText()));

        ResultSet r = p.executeQuery();

        if (r.next()) {
            cmbSupplierId.setValue(r.getInt("supplier_id"));
            dpOrderDate.setValue(r.getDate("order_date").toLocalDate());
            txtTotalAmount.setText(r.getString("total_amount"));
            cmbStatus.setValue(r.getString("status"));
        } else {
            showAlert("Purchase Order Not Found!");
        }

    } catch (Exception e) {
        e.printStackTrace();
        showAlert("Search Failed!");
    }
}
///////////////////////////////////////////////////////////////////////////////
    @FXML
    void btnUpdateOnAction(ActionEvent event) {
       try {
            String sql = "UPDATE PurchaseOrder SET supplier_id=?,order_date=?,total_amount=?,status=? WHERE po_id=?";
            PreparedStatement p = DBConnection.getInstance().getConnection().prepareStatement(sql);
            p.setInt(1, cmbSupplierId.getValue());
            p.setDate(2, Date.valueOf(dpOrderDate.getValue()));
            p.setDouble(3, Double.parseDouble(txtTotalAmount.getText()));
            p.setString(4, cmbStatus.getValue());
            p.setInt(5, Integer.parseInt(txtPoId.getText()));
            p.executeUpdate();
            showAlert("Updated Successfully!");
            loadTable();
            btnClearOnAction(event);
        } catch (Exception e) {
            showAlert("Update Failed!");
        }
    }
/////////////////////////////////////////////////////////////////////////////
    @FXML
    void btnViewOnAction(ActionEvent event) {
        loadTable();

    } 
////////////////////////////////////////////////////////////////////////////
    @FXML
    void btnManageItemsOnAction(ActionEvent event) {
    try {
        Parent root = FXMLLoader.load(
                getClass().getResource("/view/PurchaseOrderItemView.fxml")
        );

        Stage stage = new Stage();
        stage.setScene(new Scene(root));
        stage.setTitle("Purchase Order Item Management");
        stage.show();

    } catch (IOException e) {
        e.printStackTrace();
    }
    }    
///////////////////////////////////////////////////////////////////////////////    
 private void loadTable() {
        ObservableList<PurchaseOrder> list = FXCollections.observableArrayList();
        try {
            ResultSet r = DBConnection.getInstance().getConnection()
                    .createStatement().executeQuery("SELECT * FROM PurchaseOrder");

            while (r.next()) {
                list.add(new PurchaseOrder(
                        r.getInt("po_id"),
                        r.getInt("supplier_id"),
                        r.getDate("order_date").toLocalDate(),
                        r.getDouble("total_amount"),
                        r.getString("status")));
            }
            tblPurchaseOrder.setItems(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showAlert(String msg) {
        new Alert(Alert.AlertType.INFORMATION, msg).show();
    }
}
