
package lk.ijse.dmmobilephonearcadesystem.controller;


import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.dmmobilephonearcadesystem.db.DBConnection;
import lk.ijse.dmmobilephonearcadesystem.model.Stock;
import javafx.beans.property.SimpleStringProperty;
public class StockController {
  
    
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
    private ComboBox<Integer> cmbProductId;

    @FXML
    private TableColumn<Stock, Integer> colProductId;

    @FXML
    private TableColumn<Stock, String> colProductName;
 
    @FXML
    private TableColumn<Stock, Integer> colQuantity;

    @FXML
    private TableColumn<Stock,Integer> colStockId;

    @FXML
    private TableView<Stock> tblStock;

    @FXML
    private TextField txtQuantity;
    
    @FXML 
    private TextField txtSearch;

    
    @FXML
    private TextField txtStockId;
    private Map<Integer, String> productNames = new HashMap<>();
    private ObservableList<Stock> stockList = FXCollections.observableArrayList();
 ////////////////////////////////////////////////////////////////////////////   
    @FXML
    public void initialize() {

    colStockId.setCellValueFactory(new PropertyValueFactory<>("stock_id"));
    colProductId.setCellValueFactory(new PropertyValueFactory<>("product_id"));
    colProductName.setCellValueFactory(data -> new SimpleStringProperty(
            productNames.getOrDefault(data.getValue().getProduct_id(), "")));
    colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));

    loadProductIds();
    loadStock();

    tblStock.setOnMouseClicked(e -> {
        Stock s = tblStock.getSelectionModel().getSelectedItem();

        if (s != null) {
            txtStockId.setText(String.valueOf(s.getStock_id()));
            cmbProductId.setValue(s.getProduct_id());
            txtQuantity.setText(String.valueOf(s.getQuantity()));
        }
    });
 }
  ////////////////////////////////////////////////////////////////////////  
    @FXML
    void btnAddOnAction(ActionEvent event) {
     try {
            if (cmbProductId.getValue() == null ||
                    txtQuantity.getText().trim().isEmpty()) {
                return;
            }

            String sql = "INSERT INTO Stock (product_id, quantity) VALUES (?, ?)";

            PreparedStatement pstm = DBConnection.getInstance()
                    .getConnection().prepareStatement(sql);

            pstm.setInt(1, cmbProductId.getValue());
            pstm.setInt(2, Integer.parseInt(txtQuantity.getText()));

            pstm.executeUpdate();
            loadStock();
            btnClearOnAction(null);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
//////////////////////////////////////////////////////////////////////////////
    @FXML
    void btnClearOnAction(ActionEvent event) {

        txtStockId.clear();
        cmbProductId.getSelectionModel().clearSelection();
        txtQuantity.clear();
        txtSearch.clear();
        tblStock.getSelectionModel().clearSelection();
    }
////////////////////////////////////////////////////////////////////////////
    @FXML
    void btnDeleteOnAction(ActionEvent event) {

         try {
            if (txtStockId.getText().trim().isEmpty()) {
                return;
            }

            String sql = "DELETE FROM Stock WHERE stock_id=?";

            PreparedStatement pstm = DBConnection.getInstance()
                    .getConnection().prepareStatement(sql);

            pstm.setInt(1, Integer.parseInt(txtStockId.getText()));
            pstm.executeUpdate();

            loadStock();
            btnClearOnAction(null);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
//////////////////////////////////////////////////////////////////////////////
    @FXML
    void btnSearchOnAction(ActionEvent event) {

    searchStock();

    }
//////////////////////////////////////////////////////////////////////////////
    @FXML
    void btnUpdateOnAction(ActionEvent event) {

        try {
            if (txtStockId.getText().trim().isEmpty() ||
                    cmbProductId.getValue() == null ||
                    txtQuantity.getText().trim().isEmpty()) {
                return;
            }

            String sql = "UPDATE Stock SET product_id=?, quantity=? WHERE stock_id=?";

            PreparedStatement pstm = DBConnection.getInstance()
                    .getConnection().prepareStatement(sql);

            pstm.setInt(1, cmbProductId.getValue());
            pstm.setInt(2, Integer.parseInt(txtQuantity.getText()));
            pstm.setInt(3, Integer.parseInt(txtStockId.getText()));

            pstm.executeUpdate();
            loadStock();
            btnClearOnAction(null);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
///////////////////////////////////////////////////////////////////
    @FXML
    void btnViewOnAction(ActionEvent event) {

        txtSearch.clear();
        loadStock();
    }
//////////////////////////////////////////////////////////////////////
    @FXML
    void cmbProductIdOnAction(ActionEvent event) {

    }
////////////////////////////////////////////////////////////////
    @FXML
    void txtSearchOnAction(ActionEvent event) {
        searchStock();

    }
     private void searchStock() {
        try {
            String sql = "SELECT * FROM Stock WHERE CAST(product_id AS CHAR) LIKE ?";

            PreparedStatement pstm = DBConnection.getInstance()
                    .getConnection().prepareStatement(sql);

            pstm.setString(1, "%" + txtSearch.getText().trim() + "%");

            ResultSet rs = pstm.executeQuery();
            stockList.clear();

            while (rs.next()) {
                stockList.add(new Stock(
                        rs.getInt("stock_id"),
                        rs.getInt("product_id"),
                        rs.getInt("quantity")));
            }

            tblStock.setItems(stockList);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //////////////////////////////////////////////////////////////////////
     private void loadProductIds() {

    try {
        String sql = "SELECT product_id, product_name FROM Product";

        PreparedStatement pst = DBConnection.getInstance()
                .getConnection().prepareStatement(sql);

        ResultSet rs = pst.executeQuery();

        cmbProductId.getItems().clear();
        productNames.clear();

        while (rs.next()) {
            int id = rs.getInt("product_id");

            cmbProductId.getItems().add(id);
            productNames.put(id, rs.getString("product_name"));
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
     //////////////////////////////////////////////////
 
 ///////////////////////////////////////////////////////////////////////
 private void loadStock() {
        stockList.clear();

        String sql = "SELECT * FROM Stock";

        try {
            PreparedStatement pstm = DBConnection.getInstance()
                    .getConnection().prepareStatement(sql);

            ResultSet rs = pstm.executeQuery();

            while (rs.next()) {
                Stock stock = new Stock(
                        rs.getInt("stock_id"),
                        rs.getInt("product_id"),
                        rs.getInt("quantity"));

                stockList.add(stock);
            }

            tblStock.setItems(stockList);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }  
}
