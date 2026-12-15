package lk.ijse.dmmobilephonearcadesystem.controller;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

import lk.ijse.dmmobilephonearcadesystem.db.DBConnection;
import lk.ijse.dmmobilephonearcadesystem.model.Delivery;

import javafx.scene.control.Alert;

import java.sql.SQLException;

import javafx.scene.control.Alert;

import java.sql.SQLException;

import javafx.scene.control.Alert;

import java.sql.SQLException;

public class DeliveryController {

    @FXML private Label btnAdd, btnClear, btnDelete;
    @FXML private Label btnSearch, btnUpdate, btnView;

    @FXML private ComboBox<Integer> cmbDriverUserId;
    @FXML private ComboBox<Integer> cmbOrderId;
    @FXML private ComboBox<String> cmbStatus;

    @FXML private TableColumn<Delivery, String> colDeliveryAddress;
    @FXML private TableColumn<Delivery, LocalDate> colDeliveryDate;
    @FXML private TableColumn<Delivery, Integer> colDeliveryId;
    @FXML private TableColumn<Delivery, Integer> colDriverUserId;
    @FXML private TableColumn<Delivery, Integer> colOrderId;
    @FXML private TableColumn<Delivery, String> colStatus;

    @FXML private DatePicker dpDeliveryDate;
    @FXML private TableView<Delivery> tblDelivery;
    @FXML private TextArea txtDeliveryAddress;
    @FXML private TextField txtDeliveryId;

    private ObservableList<Delivery> deliveryList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        colDeliveryId.setCellValueFactory(new PropertyValueFactory<>("delivery_id"));
        colOrderId.setCellValueFactory(new PropertyValueFactory<>("order_id"));
        colDriverUserId.setCellValueFactory(new PropertyValueFactory<>("driver_user_id"));
        colDeliveryAddress.setCellValueFactory(new PropertyValueFactory<>("delivery_address"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colDeliveryDate.setCellValueFactory(new PropertyValueFactory<>("delivery_date"));

        cmbStatus.getItems().addAll(
                "Pending", "In Transit", "Delivered", "Cancelled");

        loadOrderIds();
        loadDriverIds();
        loadTable();

        tblDelivery.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> {
                    if (newVal != null) {
                        txtDeliveryId.setText(String.valueOf(newVal.getDelivery_id()));
                        cmbOrderId.setValue(newVal.getOrder_id());
                        cmbDriverUserId.setValue(newVal.getDriver_user_id());
                        txtDeliveryAddress.setText(newVal.getDelivery_address());
                        cmbStatus.setValue(newVal.getStatus());
                        dpDeliveryDate.setValue(newVal.getDelivery_date());
                    }
                });
    }

    @FXML
    void btnAddOnAction(MouseEvent event) {

        if (cmbOrderId.getValue() == null
                || cmbDriverUserId.getValue() == null
                || cmbStatus.getValue() == null
                || dpDeliveryDate.getValue() == null
                || txtDeliveryAddress.getText().isBlank()) {

            showAlert("Please fill all fields!");
            return;
        }

        String sql = "INSERT INTO Delivery "
                + "(order_id, driver_user_id, delivery_address, status, delivery_date) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement p = DBConnection.getInstance()
                .getConnection().prepareStatement(sql)) {

            p.setInt(1, cmbOrderId.getValue());
            p.setInt(2, cmbDriverUserId.getValue());
            p.setString(3, txtDeliveryAddress.getText().trim());
            p.setString(4, cmbStatus.getValue());
            p.setDate(5, Date.valueOf(dpDeliveryDate.getValue()));

            p.executeUpdate();

            showAlert("Delivery Added Successfully!");
            loadTable();
            btnClearOnAction(event);

        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Add Failed: " + e.getMessage());
        }
    }

    @FXML
    void btnClearOnAction(MouseEvent event) {

        txtDeliveryId.clear();
        txtDeliveryAddress.clear();
        cmbOrderId.setValue(null);
        cmbDriverUserId.setValue(null);
        cmbStatus.setValue(null);
        dpDeliveryDate.setValue(null);
        tblDelivery.getSelectionModel().clearSelection();
    }

    @FXML
    void btnDeleteOnAction(MouseEvent event) {

        if (txtDeliveryId.getText().isBlank()) {
            showAlert("Please select a delivery!");
            return;
        }

        try (PreparedStatement p = DBConnection.getInstance()
                .getConnection().prepareStatement(
                        "DELETE FROM Delivery WHERE delivery_id=?")) {

            p.setInt(1, Integer.parseInt(txtDeliveryId.getText()));

            if (p.executeUpdate() > 0) {
                showAlert("Delivery Deleted Successfully!");
                loadTable();
                btnClearOnAction(event);
            } else {
                showAlert("Delivery Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Delete Failed: " + e.getMessage());
        }
    }

    @FXML
    void btnSearchOnAction(MouseEvent event) {

        if (txtDeliveryId.getText().isBlank()) {
            showAlert("Please enter Delivery ID!");
            return;
        }

        try (PreparedStatement p = DBConnection.getInstance()
                .getConnection().prepareStatement(
                        "SELECT * FROM Delivery WHERE delivery_id=?")) {

            p.setInt(1, Integer.parseInt(txtDeliveryId.getText()));

            ResultSet r = p.executeQuery();

            if (r.next()) {
                cmbOrderId.setValue(r.getInt("order_id"));
                cmbDriverUserId.setValue(r.getInt("driver_user_id"));
                txtDeliveryAddress.setText(r.getString("delivery_address"));
                cmbStatus.setValue(r.getString("status"));

                Date date = r.getDate("delivery_date");
                dpDeliveryDate.setValue(date == null ? null : date.toLocalDate());

            } else {
                showAlert("Delivery Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Search Failed: " + e.getMessage());
        }
    }

    @FXML
    void btnUpdateOnAction(MouseEvent event) {

        if (txtDeliveryId.getText().isBlank()) {
            showAlert("Please select a delivery!");
            return;
        }

        try {
            String sql = "UPDATE Delivery SET order_id=?, driver_user_id=?, "
                    + "delivery_address=?, status=?, delivery_date=? "
                    + "WHERE delivery_id=?";

            PreparedStatement p = DBConnection.getInstance()
                    .getConnection().prepareStatement(sql);

            p.setInt(1, cmbOrderId.getValue());
            p.setInt(2, cmbDriverUserId.getValue());
            p.setString(3, txtDeliveryAddress.getText().trim());
            p.setString(4, cmbStatus.getValue());
            p.setDate(5, Date.valueOf(dpDeliveryDate.getValue()));
            p.setInt(6, Integer.parseInt(txtDeliveryId.getText()));

            if (p.executeUpdate() > 0) {
                showAlert("Delivery Updated Successfully!");
                loadTable();
                btnClearOnAction(event);
            } else {
                showAlert("Delivery Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Update Failed: " + e.getMessage());
        }
    }

    @FXML
    void btnViewOnAction(MouseEvent event) {
        loadTable();
    }

    private void loadOrderIds() {

        try {
            String sql = "SELECT order_id FROM Sale";

            PreparedStatement p = DBConnection.getInstance()
                    .getConnection().prepareStatement(sql);

            ResultSet r = p.executeQuery();
            cmbOrderId.getItems().clear();

            while (r.next()) {
                cmbOrderId.getItems().add(r.getInt("order_id"));
            }

            System.out.println("Order IDs: " + cmbOrderId.getItems());

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadDriverIds() {

        try {
            String sql = "SELECT user_id FROM User";

            PreparedStatement p = DBConnection.getInstance()
                    .getConnection().prepareStatement(sql);

            ResultSet r = p.executeQuery();
            cmbDriverUserId.getItems().clear();

            while (r.next()) {
                cmbDriverUserId.getItems().add(r.getInt("user_id"));
            }

            System.out.println("Driver IDs: " + cmbDriverUserId.getItems());

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadTable() {

        deliveryList.clear();

        try {
            String sql = "SELECT * FROM Delivery";

            PreparedStatement p = DBConnection.getInstance()
                    .getConnection().prepareStatement(sql);

            ResultSet r = p.executeQuery();

            while (r.next()) {
                Date date = r.getDate("delivery_date");

                deliveryList.add(new Delivery(
                        r.getInt("delivery_id"),
                        r.getInt("order_id"),
                        r.getInt("driver_user_id"),
                        r.getString("delivery_address"),
                        r.getString("status"),
                        date == null ? null : date.toLocalDate()
                ));
            }

            tblDelivery.setItems(deliveryList);

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Table Load Failed!");
        }
    }

    private void showAlert(String msg) {
        new Alert(Alert.AlertType.INFORMATION, msg).showAndWait();
    }
}
