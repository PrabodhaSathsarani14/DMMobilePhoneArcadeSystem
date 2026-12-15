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
import lk.ijse.dmmobilephonearcadesystem.model.SaleItem;

public class SaleItemController {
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
    private ComboBox<Integer> cmbOrderId;

    @FXML
    private ComboBox<Integer> cmbStockId;

    @FXML
    private TableColumn<SaleItem, Double> colLineTotal;

    @FXML
    private TableColumn<SaleItem, Integer> colOrderId;

    @FXML
    private TableColumn<SaleItem, Integer> colOrderItemId;

    @FXML
    private TableColumn<SaleItem, Integer> colQuantity;

    @FXML
    private TableColumn<SaleItem, Integer> colStockId;

    @FXML
    private TableColumn<SaleItem, Double> colUnitPrice;

    @FXML
    private TableView<SaleItem> tblSaleItem;

    @FXML
    private TextField txtLineTotal;

    @FXML
    private TextField txtOrderItemId;

    @FXML
    private TextField txtQuantity;

    @FXML
    private TextField txtUnitPrice;
    
     @FXML
    public void initialize() {
        colOrderItemId.setCellValueFactory(new PropertyValueFactory<>("order_item_id"));
        colOrderId.setCellValueFactory(new PropertyValueFactory<>("order_id"));
        colStockId.setCellValueFactory(new PropertyValueFactory<>("stock_id"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unit_price"));
        colLineTotal.setCellValueFactory(new PropertyValueFactory<>("line_total"));

        loadCombo(cmbOrderId, "SELECT order_id FROM Sale");
        loadCombo(cmbStockId, "SELECT stock_id FROM Stock");
        loadTable();
    }
/////////////////////////////////////////////////////////////////////////////////////
    @FXML
    void btnAddOnAction(ActionEvent event) {
      try {
            String sql = "INSERT INTO SaleItem (order_id,stock_id,quantity,unit_price,line_total) VALUES (?,?,?,?,?)";
            PreparedStatement p = DBConnection.getInstance().getConnection().prepareStatement(sql);

            p.setInt(1, cmbOrderId.getValue());
            p.setInt(2, cmbStockId.getValue());
            p.setInt(3, Integer.parseInt(txtQuantity.getText()));
            p.setDouble(4, Double.parseDouble(txtUnitPrice.getText()));
            p.setDouble(5, Double.parseDouble(txtLineTotal.getText()));

            p.executeUpdate();
            loadTable();
            btnClearOnAction(event);
            showAlert("Sale Item Added Successfully!");
        } catch (Exception e) {
            showAlert("Add Failed!");
        }
    }
///////////////////////////////////////////////////////////////////////////////
    @FXML
    void btnClearOnAction(ActionEvent event) {
        txtOrderItemId.clear();
        txtQuantity.clear();
        txtUnitPrice.clear();
        txtLineTotal.clear();
        cmbOrderId.setValue(null);
        cmbStockId.setValue(null);
        tblSaleItem.getSelectionModel().clearSelection();
    }
//////////////////////////////////////////////////////////////////////////
    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        try {
            PreparedStatement p = DBConnection.getInstance().getConnection()
                    .prepareStatement("DELETE FROM SaleItem WHERE order_item_id=?");
            p.setInt(1, Integer.parseInt(txtOrderItemId.getText()));
            p.executeUpdate();
            loadTable();
            btnClearOnAction(event);
            showAlert("Deleted Successfully!");
        } catch (Exception e) {
            showAlert("Delete Failed!");
        }
    }
////////////////////////////////////////////////////////////////////////////
    @FXML
    void btnSearchOnAction(ActionEvent event) {
      try {
            PreparedStatement p = DBConnection.getInstance().getConnection()
                    .prepareStatement("SELECT * FROM SaleItem WHERE order_item_id=?");
            p.setInt(1, Integer.parseInt(txtOrderItemId.getText()));
            ResultSet r = p.executeQuery();

            if (r.next()) {
                cmbOrderId.setValue(r.getInt("order_id"));
                cmbStockId.setValue(r.getInt("stock_id"));
                txtQuantity.setText(r.getString("quantity"));
                txtUnitPrice.setText(r.getString("unit_price"));
                txtLineTotal.setText(r.getString("line_total"));
            } else showAlert("Sale Item Not Found!");

        } catch (Exception e) {
            showAlert("Search Failed!");
        }
    }
////////////////////////////////////////////////////////////////////////////
    @FXML
    void btnUpdateOnAction(ActionEvent event) {
          try {
            String sql = "UPDATE SaleItem SET order_id=?,stock_id=?,quantity=?,unit_price=?,line_total=? WHERE order_item_id=?";
            PreparedStatement p = DBConnection.getInstance().getConnection().prepareStatement(sql);

            p.setInt(1, cmbOrderId.getValue());
            p.setInt(2, cmbStockId.getValue());
            p.setInt(3, Integer.parseInt(txtQuantity.getText()));
            p.setDouble(4, Double.parseDouble(txtUnitPrice.getText()));
            p.setDouble(5, Double.parseDouble(txtLineTotal.getText()));
            p.setInt(6, Integer.parseInt(txtOrderItemId.getText()));

            p.executeUpdate();
            loadTable();
            showAlert("Updated Successfully!");
        } catch (Exception e) {
            showAlert("Update Failed!");
        }
    }
////////////////////////////////////////////////////////////////////////////
    @FXML
    void btnViewOnAction(ActionEvent event) {
        loadTable();

    } 
/////////////////////////////////////////////////////////////////////////////
 private void loadTable() {
        ObservableList<SaleItem> list = FXCollections.observableArrayList();

        try {
            ResultSet r = DBConnection.getInstance().getConnection()
                    .createStatement().executeQuery("SELECT * FROM SaleItem");

            while (r.next()) {
                list.add(new SaleItem(
                        r.getInt("order_item_id"),
                        r.getInt("order_id"),
                        r.getInt("stock_id"),
                        r.getInt("quantity"),
                        r.getDouble("unit_price"),
                        r.getDouble("line_total")
                ));
            }
            tblSaleItem.setItems(list);
        } catch (Exception e) {
            showAlert("Table Load Failed!");
        }
    }

    private void loadCombo(ComboBox<Integer> combo, String sql) {
        try {
            ResultSet r = DBConnection.getInstance().getConnection()
                    .createStatement().executeQuery(sql);

            while (r.next()) {
                combo.getItems().add(r.getInt(1));
            }
        } catch (Exception e) {
            showAlert("Combo Load Failed!");
        }
    }

    private void showAlert(String msg) {
        new Alert(Alert.AlertType.INFORMATION, msg).show();
    }
}
