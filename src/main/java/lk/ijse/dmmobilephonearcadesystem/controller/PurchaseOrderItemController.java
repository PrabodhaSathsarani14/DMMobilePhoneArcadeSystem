package lk.ijse.dmmobilephonearcadesystem.controller;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.dmmobilephonearcadesystem.db.DBConnection;
import lk.ijse.dmmobilephonearcadesystem.model.PurchaseOrderItem;

public class PurchaseOrderItemController {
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
    private ComboBox<Integer> cmbPoId;

    @FXML
    private ComboBox<Integer> cmbProductId;

    @FXML
    private TableColumn<PurchaseOrderItem, Integer> colPoId;

    @FXML
    private TableColumn<PurchaseOrderItem, Integer> colPoItemId;

    @FXML
    private TableColumn<PurchaseOrderItem, Integer> colProductId;

    @FXML
    private TableColumn<PurchaseOrderItem, Integer> colQuantity;

    @FXML
    private TableColumn<PurchaseOrderItem, Double> colUnitPrice;

    @FXML
    private TableView<PurchaseOrderItem> tblPurchaseOrderItem;

    @FXML
    private TextField txtPoItemId;

    @FXML
    private TextField txtQuantity;

    @FXML
    private TextField txtUnitPrice;
////////////////////////////////////////////////////////////////////////
   @FXML
    public void initialize() {
        colPoItemId.setCellValueFactory(new PropertyValueFactory<>("po_item_id"));
        colPoId.setCellValueFactory(new PropertyValueFactory<>("po_id"));
        colProductId.setCellValueFactory(new PropertyValueFactory<>("product_id"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unit_price"));

        loadPoIds();
        loadProductIds();
        loadTable();
    }

    private void loadPoIds() {
        try {
            ResultSet r = DBConnection.getInstance().getConnection()
                    .createStatement().executeQuery("SELECT po_id FROM PurchaseOrder");

            while (r.next()) {
                cmbPoId.getItems().add(r.getInt("po_id"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadProductIds() {
        try {
            ResultSet r = DBConnection.getInstance().getConnection()
                    .createStatement().executeQuery("SELECT product_id FROM Product");

            while (r.next()) {
                cmbProductId.getItems().add(r.getInt("product_id"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    } 
////////////////////////////////////////////////////////////////////////
    @FXML
    void btnAddOnAction(ActionEvent event) {
    try {
            String sql = "INSERT INTO PurchaseOrderItem (po_id,product_id,quantity,unit_price) VALUES (?,?,?,?)";
            PreparedStatement p = DBConnection.getInstance().getConnection().prepareStatement(sql);

            p.setInt(1, cmbPoId.getValue());
            p.setInt(2, cmbProductId.getValue());
            p.setInt(3, Integer.parseInt(txtQuantity.getText()));
            p.setDouble(4, Double.parseDouble(txtUnitPrice.getText()));

            p.executeUpdate();
            showAlert("Added Successfully!");
            loadTable();
            btnClearOnAction(event);

        } catch (Exception e) {
            showAlert("Add Failed!");
        }
    }
///////////////////////////////////////////////////////////////////////
    @FXML
    void btnClearOnAction(ActionEvent event) {
        txtPoItemId.clear();
        cmbPoId.setValue(null);
        cmbProductId.setValue(null);
        txtQuantity.clear();
        txtUnitPrice.clear();
        tblPurchaseOrderItem.getSelectionModel().clearSelection();
    }
///////////////////////////////////////////////////////////////////////
    @FXML
    void btnDeleteOnAction(ActionEvent event) {
    try {
            String sql = "DELETE FROM PurchaseOrderItem WHERE po_item_id=?";
            PreparedStatement p = DBConnection.getInstance().getConnection().prepareStatement(sql);

            p.setInt(1, Integer.parseInt(txtPoItemId.getText()));

            p.executeUpdate();
            showAlert("Deleted Successfully!");
            loadTable();
            btnClearOnAction(event);

        } catch (Exception e) {
            showAlert("Delete Failed!");
        }
    }
///////////////////////////////////////////////////////////////////////
    @FXML
    void btnSearchOnAction(ActionEvent event) {
    try {
            String sql = "SELECT * FROM PurchaseOrderItem WHERE po_item_id=?";
            PreparedStatement p = DBConnection.getInstance().getConnection().prepareStatement(sql);

            p.setInt(1, Integer.parseInt(txtPoItemId.getText()));

            ResultSet r = p.executeQuery();

            if (r.next()) {
                cmbPoId.setValue(r.getInt("po_id"));
                cmbProductId.setValue(r.getInt("product_id"));
                txtQuantity.setText(String.valueOf(r.getInt("quantity")));
                txtUnitPrice.setText(String.valueOf(r.getDouble("unit_price")));
            } else {
                showAlert("Purchase Order Item Not Found!");
            }

        } catch (Exception e) {
            showAlert("Search Failed!");
        }
    }
////////////////////////////////////////////////////////////////////////
    @FXML
    void btnUpdateOnAction(ActionEvent event) {
    try {
            String sql = "UPDATE PurchaseOrderItem SET po_id=?,product_id=?,quantity=?,unit_price=? WHERE po_item_id=?";
            PreparedStatement p = DBConnection.getInstance().getConnection().prepareStatement(sql);

            p.setInt(1, cmbPoId.getValue());
            p.setInt(2, cmbProductId.getValue());
            p.setInt(3, Integer.parseInt(txtQuantity.getText()));
            p.setDouble(4, Double.parseDouble(txtUnitPrice.getText()));
            p.setInt(5, Integer.parseInt(txtPoItemId.getText()));

            p.executeUpdate();
            showAlert("Updated Successfully!");
            loadTable();
            btnClearOnAction(event);

        } catch (Exception e) {
            showAlert("Update Failed!");
        }
    }
////////////////////////////////////////////////////////////////////////
    @FXML
    void btnViewOnAction(ActionEvent event) {
    loadTable();
    
    } 
/////////////////////////////////////////////////////////////////////////    
  

    private void loadTable() {
        ObservableList<PurchaseOrderItem> list = FXCollections.observableArrayList();

        try {
            ResultSet r = DBConnection.getInstance().getConnection()
                    .createStatement().executeQuery("SELECT * FROM PurchaseOrderItem");

            while (r.next()) {
                list.add(new PurchaseOrderItem(
                        r.getInt("po_item_id"),
                        r.getInt("po_id"),
                        r.getInt("product_id"),
                        r.getInt("quantity"),
                        r.getDouble("unit_price")
                ));
            }

            tblPurchaseOrderItem.setItems(list);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showAlert(String msg) {
        new Alert(Alert.AlertType.INFORMATION, msg).show();
    } 
}
