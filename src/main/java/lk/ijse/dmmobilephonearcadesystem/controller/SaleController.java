package lk.ijse.dmmobilephonearcadesystem.controller;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDateTime;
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
import lk.ijse.dmmobilephonearcadesystem.model.Sale;

public class SaleController {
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
    private Button btnManageItems;

    @FXML
    private ComboBox<Integer> cmbCustomerId;

    @FXML
    private ComboBox<String> cmbSaleType;

    
    @FXML
    private TableView<Sale> tblSale;

    @FXML
    private ComboBox<Integer> cmbUserId;

    @FXML
    private TableColumn<Sale, Integer> colCustomerId;

    @FXML
    private TableColumn<Sale, Double> colDiscountAmount;

    @FXML
    private TableColumn<Sale, Double> colNetAmount;

    @FXML
    private TableColumn<Sale, LocalDateTime> colOrderDate;

    @FXML
    private TableColumn<Sale, Integer> colOrderId;

    @FXML
    private TableColumn<Sale, String> colSaleType;

    @FXML
    private TableColumn<Sale, Integer> colUserId;

    @FXML
    private DatePicker dpOrderDate;

    @FXML
    private TextField txtDiscountAmount;

    @FXML
    private TextField txtNetAmount;

    @FXML
    private TextField txtOrderId;

 @FXML
 public void initialize() {

    colOrderId.setCellValueFactory(new PropertyValueFactory<>("order_id"));
    colCustomerId.setCellValueFactory(new PropertyValueFactory<>("customer_id"));
    colUserId.setCellValueFactory(new PropertyValueFactory<>("user_id"));
    colOrderDate.setCellValueFactory(new PropertyValueFactory<>("order_date"));
    colSaleType.setCellValueFactory(new PropertyValueFactory<>("sale_type"));
    colNetAmount.setCellValueFactory(new PropertyValueFactory<>("net_amount"));
    colDiscountAmount.setCellValueFactory(new PropertyValueFactory<>("discount_amount"));

    cmbSaleType.getItems().addAll("Retail", "Wholesale");

    loadCustomerIds();
    loadUserIds();
    loadTable();
}
    //////////////////////////////////////////////////////////////////////
    @FXML
    void btnAddOnAction(ActionEvent event) {
       try {
            String sql = "INSERT INTO Sale (customer_id,user_id,order_date,sale_type,net_amount,discount_amount) VALUES (?,?,?,?,?,?)";
            PreparedStatement p = DBConnection.getInstance().getConnection().prepareStatement(sql);

            p.setInt(1, cmbCustomerId.getValue());
            p.setInt(2, cmbUserId.getValue());
            p.setTimestamp(3, Timestamp.valueOf(dpOrderDate.getValue().atStartOfDay()));
            p.setString(4, cmbSaleType.getValue());
            p.setDouble(5, Double.parseDouble(txtNetAmount.getText()));
            p.setDouble(6, Double.parseDouble(txtDiscountAmount.getText()));

            p.executeUpdate();
            showAlert("Sale Added Successfully!");
            loadTable();
            btnClearOnAction(event);
        } catch (Exception e) {
            showAlert("Add Failed!");
        }
    }
    ////////////////////////////////////////////////////////////

    @FXML
    void btnClearOnAction(ActionEvent event) {
        txtOrderId.clear();
        cmbCustomerId.setValue(null);
        cmbUserId.setValue(null);
        cmbSaleType.setValue(null);
        dpOrderDate.setValue(null);
        txtNetAmount.clear();
        txtDiscountAmount.clear();
        tblSale.getSelectionModel().clearSelection();
    }
/////////////////////////////////////////////////////////////////////
    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        try {
            PreparedStatement p = DBConnection.getInstance().getConnection()
                    .prepareStatement("DELETE FROM Sale WHERE order_id=?");
            p.setInt(1, Integer.parseInt(txtOrderId.getText()));
            p.executeUpdate();

            showAlert("Sale Deleted Successfully!");
            loadTable();
            btnClearOnAction(event);
        } catch (Exception e) {
            showAlert("Delete Failed!");
        }
    }
////////////////////////////////////////////////////////////////////////
    @FXML
    void btnSearchOnAction(ActionEvent event) {
         try {
            PreparedStatement p = DBConnection.getInstance().getConnection()
                    .prepareStatement("SELECT * FROM Sale WHERE order_id=?");
            p.setInt(1, Integer.parseInt(txtOrderId.getText()));
            ResultSet r = p.executeQuery();

            if (r.next()) {
                cmbCustomerId.setValue(r.getInt("customer_id"));
                cmbUserId.setValue(r.getInt("user_id"));
                dpOrderDate.setValue(r.getTimestamp("order_date").toLocalDateTime().toLocalDate());
                cmbSaleType.setValue(r.getString("sale_type"));
                txtNetAmount.setText(r.getString("net_amount"));
                txtDiscountAmount.setText(r.getString("discount_amount"));
            } else showAlert("Sale Not Found!");

        } catch (Exception e) {
            showAlert("Search Failed!");
        }
    }
////////////////////////////////////////////////////////////////////
    @FXML
    void btnUpdateOnAction(ActionEvent event) {
         try {
            String sql = "UPDATE Sale SET customer_id=?,user_id=?,order_date=?,sale_type=?,net_amount=?,discount_amount=? WHERE order_id=?";
            PreparedStatement p = DBConnection.getInstance().getConnection().prepareStatement(sql);

            p.setInt(1, cmbCustomerId.getValue());
            p.setInt(2, cmbUserId.getValue());
            p.setTimestamp(3, Timestamp.valueOf(dpOrderDate.getValue().atStartOfDay()));
            p.setString(4, cmbSaleType.getValue());
            p.setDouble(5, Double.parseDouble(txtNetAmount.getText()));
            p.setDouble(6, Double.parseDouble(txtDiscountAmount.getText()));
            p.setInt(7, Integer.parseInt(txtOrderId.getText()));

            p.executeUpdate();
            showAlert("Sale Updated Successfully!");
            loadTable();
            btnClearOnAction(event);
        } catch (Exception e) {
            showAlert("Update Failed!");
        }
    }
/////////////////////////////////////////////////////////////////////
    @FXML
    void btnViewOnAction(ActionEvent event) {
        loadTable();

    }  
    
///////////////////////////////////////////////////////////////////////
    @FXML
    void btnManageItemsOnAction(ActionEvent event) {
     try {
        Parent root = FXMLLoader.load(
                getClass().getResource("/view/SaleItemView.fxml")
        );

        Stage stage = new Stage();
        stage.setScene(new Scene(root));
        stage.setTitle("Sale Item Management");
        stage.show();

    } catch (IOException e) {
        e.printStackTrace();
    }
    }
    
//////////////////////////////////////////////////////////////////////
 private void loadTable() {
        ObservableList<Sale> list = FXCollections.observableArrayList();

        try {
            ResultSet r = DBConnection.getInstance().getConnection()
                    .createStatement().executeQuery("SELECT * FROM Sale");

            while (r.next()) {
                list.add(new Sale(
                        r.getInt("order_id"),
                        r.getInt("customer_id"),
                        r.getInt("user_id"),
                        r.getTimestamp("order_date").toLocalDateTime(),
                        r.getString("sale_type"),
                        r.getDouble("net_amount"),
                        r.getDouble("discount_amount")
                ));
            }
            tblSale.setItems(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
 }
 private void loadCustomerIds() {

    try {
        String sql = "SELECT customer_id FROM Customer";

        PreparedStatement p = DBConnection.getInstance()
                .getConnection().prepareStatement(sql);

        ResultSet r = p.executeQuery();
        cmbCustomerId.getItems().clear();

        while (r.next()) {
            cmbCustomerId.getItems().add(r.getInt("customer_id"));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
 private void loadUserIds() {

    try {
        String sql = "SELECT user_id FROM User";

        PreparedStatement p = DBConnection.getInstance()
                .getConnection().prepareStatement(sql);

        ResultSet r = p.executeQuery();
        cmbUserId.getItems().clear();

        while (r.next()) {
            cmbUserId.getItems().add(r.getInt("user_id"));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
  private void showAlert(String msg) {
        new Alert(Alert.AlertType.INFORMATION, msg).show();
    }
}
