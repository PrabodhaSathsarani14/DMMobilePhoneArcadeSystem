package lk.ijse.dmmobilephonearcadesystem.controller;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.dmmobilephonearcadesystem.db.DBConnection;
import lk.ijse.dmmobilephonearcadesystem.model.Customer;

public class CustomerController {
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
    private ComboBox<String> cmbCustomerType;

    @FXML
    private TableColumn<Customer, String> colAddress;

    @FXML
    private TableColumn<Customer, Integer> colCustomerId;

    @FXML
    private TableColumn<Customer, String> colCustomerType;

    @FXML
    private TableColumn<Customer, String> colEmail;

    @FXML
    private TableColumn<Customer, String> colName;

    @FXML
    private TableColumn<Customer, String> colPhone;

    @FXML
    private TableView<Customer> tblCustomer;

    @FXML
    private TextArea txtAddress;

    @FXML
    private TextField txtCustomerId;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtName;

    @FXML
    private TextField txtPhone;

  ///////////////////////////////////////////////////////////////// 
    
   @FXML
public void initialize() {

    cmbCustomerType.getItems().addAll("Retail", "Wholesale");

    colCustomerId.setCellValueFactory(new PropertyValueFactory<>("customer_id"));
    colName.setCellValueFactory(new PropertyValueFactory<>("name"));
    colCustomerType.setCellValueFactory(new PropertyValueFactory<>("customer_type"));
    colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
    colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
    colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));

    loadTable();

    tblCustomer.getSelectionModel().selectedItemProperty().addListener(
            (obs, oldVal, newVal) -> {
                if (newVal != null) {
                    txtCustomerId.setText(String.valueOf(newVal.getCustomer_id()));
                    txtName.setText(newVal.getName());
                    cmbCustomerType.setValue(newVal.getCustomer_type());
                    txtPhone.setText(newVal.getPhone());
                    txtEmail.setText(newVal.getEmail());
                    txtAddress.setText(newVal.getAddress());
                }
            });
}
//////////////////////////////////////////////////////////////////////////
    @FXML
    void btnAddOnAction(ActionEvent event) {

    String sql = "INSERT INTO Customer (name, customer_type, phone, email, address) VALUES (?, ?, ?, ?, ?)";

    try {
        PreparedStatement pstm = DBConnection.getInstance().getConnection().prepareStatement(sql);
        pstm.setString(1, txtName.getText());
        pstm.setString(2, cmbCustomerType.getValue());
        pstm.setString(3, txtPhone.getText());
        pstm.setString(4, txtEmail.getText());
        pstm.setString(5, txtAddress.getText());

        pstm.executeUpdate();
        loadTable();
        clearFields();

        new Alert(Alert.AlertType.INFORMATION, "Customer Added Successfully!").show();
    } catch (SQLException e) {
        e.printStackTrace();
    }
    }
///////////////////////////////////////////////////////////////////
    @FXML
    void btnClearOnAction(ActionEvent event) {

  clearFields();
 }

private void clearFields() {
    txtCustomerId.clear();
    txtName.clear();
    cmbCustomerType.setValue(null);
    txtPhone.clear();
    txtEmail.clear();
    txtAddress.clear();
    }
/////////////////////////////////////////////////////////////////
@FXML
void btnDeleteOnAction(ActionEvent event) {

    if (txtCustomerId.getText().isBlank()) {
        new Alert(Alert.AlertType.WARNING, "Please select a customer!").showAndWait();
        return;
    }

    try (PreparedStatement pst = DBConnection.getInstance().getConnection()
            .prepareStatement("DELETE FROM Customer WHERE customer_id=?")) {

        pst.setInt(1, Integer.parseInt(txtCustomerId.getText()));

        if (pst.executeUpdate() > 0) {
            loadTable();
            clearFields();
            new Alert(Alert.AlertType.INFORMATION, "Customer Deleted!").showAndWait();
        }

    } catch (SQLException e) {
        new Alert(Alert.AlertType.ERROR,
                "Cannot delete customer: " + e.getMessage()).showAndWait();
    }
}
///////////////////////////////////////////////////////////////////
    @FXML
void btnSearchOnAction(ActionEvent event) {

    if (txtCustomerId.getText().isBlank()) {
        new Alert(Alert.AlertType.WARNING, "Please enter Customer ID!").showAndWait();
        return;
    }

    try {
        String sql = "SELECT * FROM Customer WHERE customer_id=?";

        PreparedStatement pst = DBConnection.getInstance()
                .getConnection().prepareStatement(sql);

        pst.setInt(1, Integer.parseInt(txtCustomerId.getText()));

        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            txtName.setText(rs.getString("name"));
            cmbCustomerType.setValue(rs.getString("customer_type"));
            txtPhone.setText(rs.getString("phone"));
            txtEmail.setText(rs.getString("email"));
            txtAddress.setText(rs.getString("address"));
        } else {
            new Alert(Alert.AlertType.WARNING, "Customer Not Found!").showAndWait();
        }

    } catch (NumberFormatException e) {
        new Alert(Alert.AlertType.WARNING, "Customer ID must be a number!").showAndWait();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
///////////////////////////////////////////////////////////////////
    @FXML
    void btnUpdateOnAction(ActionEvent event) {
    if (txtCustomerId.getText().isBlank()) {
    new Alert(Alert.AlertType.WARNING, "Please select a customer!").showAndWait();
    return;
}
      String sql = "UPDATE Customer SET name=?, customer_type=?, phone=?, email=?, address=? WHERE customer_id=?";

    try {
        PreparedStatement pstm = DBConnection.getInstance().getConnection().prepareStatement(sql);
        pstm.setString(1, txtName.getText());
        pstm.setString(2, cmbCustomerType.getValue());
        pstm.setString(3, txtPhone.getText());
        pstm.setString(4, txtEmail.getText());
        pstm.setString(5, txtAddress.getText());
        pstm.setInt(6, Integer.parseInt(txtCustomerId.getText()));

        pstm.executeUpdate();
        loadTable();
        clearFields();

        new Alert(Alert.AlertType.INFORMATION, "Customer Updated!").show();

    } catch (SQLException | NumberFormatException e) {
        e.printStackTrace();
    }
    }
////////////////////////////////////////////////////////////////////
    @FXML
    void btnViewOnAction(ActionEvent event) {

            loadTable();

    }
///////////////////////////////////////////////////////////////////////
private void loadTable() {

    ObservableList<Customer> list = FXCollections.observableArrayList();

    String sql = "SELECT * FROM Customer";

    try {
        ResultSet rs = DBConnection.getInstance()
                .getConnection().createStatement().executeQuery(sql);

        while (rs.next()) {
            list.add(new Customer(
                    rs.getInt("customer_id"),
                    rs.getString("name"),
                    rs.getString("customer_type"),
                    rs.getString("phone"),
                    rs.getString("email"),
                    rs.getString("address")
            ));
        }

        tblCustomer.setItems(list);

    } catch (SQLException e) {
        e.printStackTrace();
    }
}    
}
