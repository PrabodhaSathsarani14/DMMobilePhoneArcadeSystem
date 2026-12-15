package lk.ijse.dmmobilephonearcadesystem.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import lk.ijse.dmmobilephonearcadesystem.db.DBConnection;


public class DashboardController {

    @FXML
    private TableColumn<LowStockItem, Integer> colProductId;

    @FXML
    private TableColumn<LowStockItem, String> colProductName;

    @FXML
    private TableColumn<LowStockItem, String> colStatus;

    @FXML
    private TableColumn<LowStockItem, Integer> colStockQuantity;

    @FXML
    private TableView<LowStockItem> tblLowStock;
    
    @FXML
    private BarChart<String, Number> chartMonthlySales;
    
    @FXML
    private StackPane contentArea;
    private Node dashboardHome;
    private ObservableList<LowStockItem> lowStockList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        colProductId.setCellValueFactory(
                new PropertyValueFactory<>("productId"));

        colProductName.setCellValueFactory(
                new PropertyValueFactory<>("productName"));

        colStatus.setCellValueFactory(
                new PropertyValueFactory<>("status"));

        colStockQuantity.setCellValueFactory(
                new PropertyValueFactory<>("quantity"));

        dashboardHome = contentArea.getChildren().get(0);
        loadLowStock();
        loadMonthlySalesChart();
        System.out.println("Dashboard Loaded Successfully!");
    }

    private void loadLowStock() {

        lowStockList.clear();

        String sql = "SELECT p.product_id, p.product_name, s.quantity "
                + "FROM Stock s "
                + "JOIN Product p ON s.product_id = p.product_id "
                + "WHERE s.quantity <= 10";

        try {
            Connection con = DBConnection.getInstance().getConnection();
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                lowStockList.add(new LowStockItem(
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getInt("quantity"),
                        "Low Stock"
                ));
            }

            tblLowStock.setItems(lowStockList);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static class LowStockItem {

        private int productId;
        private String productName;
        private int quantity;
        private String status;

        public LowStockItem(int productId, String productName,
                            int quantity, String status) {
            this.productId = productId;
            this.productName = productName;
            this.quantity = quantity;
            this.status = status;
        }

        public int getProductId() {
            return productId;
        }

        public String getProductName() {
            return productName;
        }

        public int getQuantity() {
            return quantity;
        }

        public String getStatus() {
            return status;
        }
    }

///////////////////////////////////////////////////////////////////
    @FXML
    void btnCategoryOnAction(ActionEvent event) {

    try {
        Parent root = FXMLLoader.load(
            getClass().getResource("/view/CategoryView.fxml")
        );

        contentArea.getChildren().setAll(root);

    } catch (IOException e) {
        e.printStackTrace();
    }
    }
///////////////////////////////////////////////////////////////////
    @FXML
    void btnCustomersOnAction(ActionEvent event) {

          try {
        Parent root = FXMLLoader.load(
                getClass().getResource("/view/CustomerView.fxml")
        );

        contentArea.getChildren().setAll(root);

    } catch (IOException e) {
        e.printStackTrace();
    }
    }

    @FXML
    void btnDashboardOnAction(ActionEvent event) {

        contentArea.getChildren().setAll(dashboardHome);

}
    
//////////////////////////////////////////////////
    @FXML
    void btnDeliveriesOnAction(ActionEvent event) {
 try {
        Parent root = FXMLLoader.load(
                getClass().getResource("/view/DeliveryView.fxml")
        );

        contentArea.getChildren().setAll(root);

    } catch (IOException e) {
        e.printStackTrace();
    }
    }
///////////////////////////////////////////////////////////
    @FXML
    void btnProductOnAction(ActionEvent event) {
     try {
        Parent root = FXMLLoader.load(
                getClass().getResource("/view/ProductView.fxml")
        );

        if (root instanceof javafx.scene.layout.Region) {
            ((javafx.scene.layout.Region) root).setMaxSize(
                    Double.MAX_VALUE, Double.MAX_VALUE
            );
        }

        contentArea.getChildren().setAll(root);

    } catch (IOException e) {
        e.printStackTrace();
    }
}
////////////////////////////////////////////////////////////
    @FXML
    void btnPurchaseOrdersOnAction(ActionEvent event) {
     try {
        Parent root = FXMLLoader.load(getClass().getResource("/view/PurchaseOrderView.fxml"));
        contentArea.getChildren().setAll(root);
    } catch (IOException e) {
        e.printStackTrace();
    }
    }
///////////////////////////////////////////////////////////////////////
    @FXML
    void btnReportOnAction(ActionEvent event) {
     try {
        Parent root = FXMLLoader.load(
                getClass().getResource("/view/ReportView.fxml")
        );

        contentArea.getChildren().setAll(root);

    } catch (IOException e) {
        e.printStackTrace();
    }
    }
//////////////////////////////////////////////////////////////////////////
    @FXML
    void btnSIMReloadsOnAction(ActionEvent event) {
    try {
        Parent root = FXMLLoader.load(
                getClass().getResource("/view/SIMReloadView.fxml")
        );

        contentArea.getChildren().setAll(root);

    } catch (IOException e) {
        e.printStackTrace();
    }
    }
//////////////////////////////////////////////////////////////////////////
    @FXML
    void btnSalesOnAction(ActionEvent event) {
 try {
        Parent root = FXMLLoader.load(
                getClass().getResource("/view/SaleView.fxml")
        );
        contentArea.getChildren().setAll(root);

    } catch (IOException e) {
        e.printStackTrace();
    }
    }
///////////////////////////////////////////////////////////////////////
    @FXML
    void btnSettingOnAction(ActionEvent event) {
      try {
        Parent root = FXMLLoader.load(
                getClass().getResource("/view/SettingView.fxml")
        );

        contentArea.getChildren().setAll(root);

    } catch (IOException e) {
        e.printStackTrace();
    }
    }
/////////////////////////////////////////////////////////////////////
    @FXML
    void btnStockOnAction(ActionEvent event) {

         try {
        Parent root = FXMLLoader.load(
                getClass().getResource("/view/StockView.fxml"));

        contentArea.getChildren().setAll(root);

    } catch (IOException e) {
        e.printStackTrace();
    }
    }
////////////////////////////////////////////////////////////////////////
    @FXML
    void btnSuppliersOnAction(ActionEvent event) {

        try {
        Parent root = FXMLLoader.load(
            getClass().getResource("/view/SupplierView.fxml")
        );

        contentArea.getChildren().setAll(root);

    } catch (IOException e) {
        e.printStackTrace();
    }
    }
////////////////////////////////////////////////////////////////////
    @FXML
    void btnUsersOnAction(ActionEvent event) {

        try {
        Parent root = FXMLLoader.load(
                getClass().getResource("/view/UserView.fxml")
        );
        contentArea.getChildren().setAll(root);

    } catch (IOException e) {
        e.printStackTrace();
    }
    }
/////////////////////////////////////////////////////////////////////////
    @FXML
    void btnWarrantiesOnAction(ActionEvent event) {
        try {
        Parent root = FXMLLoader.load(getClass().getResource("/view/WarrantyView.fxml"));
        contentArea.getChildren().setAll(root);
    } catch (IOException e) {
        e.printStackTrace();
    }
    }
    ///////////////////////////////////////////////////
        @FXML
    void btnRoleOnAction(ActionEvent event) {

        try {
        Parent root = FXMLLoader.load(
                getClass().getResource("/view/RoleView.fxml")
        );
        contentArea.getChildren().setAll(root);

    } catch (IOException e) {
        e.printStackTrace();
    }
}
 private void loadMonthlySalesChart() {

    XYChart.Series<String, Number> series = new XYChart.Series<>();
    series.setName("Monthly Sales");

    String sql = "SELECT DATE_FORMAT(order_date, '%b %Y') AS month, "
            + "SUM(net_amount) AS total FROM Sale "
            + "GROUP BY DATE_FORMAT(order_date, '%b %Y') "
            + "ORDER BY MIN(order_date)";

    try {
        PreparedStatement pst = DBConnection.getInstance()
                .getConnection().prepareStatement(sql);

        ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            series.getData().add(new XYChart.Data<>(
                    rs.getString("month"),
                    rs.getDouble("total")));
        }

        chartMonthlySales.getData().clear();
        chartMonthlySales.getData().add(series);

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
}