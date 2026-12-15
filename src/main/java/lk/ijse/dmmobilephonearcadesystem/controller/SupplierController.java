package lk.ijse.dmmobilephonearcadesystem.controller;


import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
//import javafx.scene.control.Button;
//import javafx.scene.control.TableColumn;
//import javafx.scene.control.TableView;
//import javafx.scene.control.TextArea;
//import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.dmmobilephonearcadesystem.db.DBConnection;
import lk.ijse.dmmobilephonearcadesystem.model.Supplier;

public class SupplierController {
   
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
    private TableColumn<Supplier, String> colAddress;

    @FXML
    private TableColumn<Supplier, String> colCompanyName;

    @FXML
    private TableColumn<Supplier, String> colContactPerson;

    @FXML
    private TableColumn<Supplier, String> colEmail;

    @FXML
    private TableColumn<Supplier, String> colPhone;

    @FXML
    private TableColumn<Supplier, Integer> colSupplierId;

    @FXML
    private TableView<Supplier> tblSupplier;

    @FXML
    private TextArea txtAddress;

    @FXML
    private TextField txtCompanyName;

    @FXML
    private TextField txtContactPerson;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtPhone;

    @FXML
    private TextField txtSupplierId;

     private ObservableList<Supplier> supplierList =FXCollections.observableArrayList();
/////////////////////////////////////////////////////////////////////////////
    @FXML
    public void initialize() {
        colSupplierId.setCellValueFactory(new PropertyValueFactory<>("supplier_id"));
        colCompanyName.setCellValueFactory(new PropertyValueFactory<>("company_name"));
        colContactPerson.setCellValueFactory(new PropertyValueFactory<>("contact_person"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));

        loadSuppliers();

        tblSupplier.getSelectionModel().selectedItemProperty()
                .addListener((obs, oldVal, newVal) -> {
                    if (newVal != null) {
                        txtSupplierId.setText(String.valueOf(newVal.getSupplier_id()));
                        txtCompanyName.setText(newVal.getCompany_name());
                        txtContactPerson.setText(newVal.getContact_person());
                        txtPhone.setText(newVal.getPhone());
                        txtEmail.setText(newVal.getEmail());
                        txtAddress.setText(newVal.getAddress());
                    }
                });
    }
///////////////////////////////////////////////////////////////////////////
    private void loadSuppliers() {
        supplierList.clear();

        try {
            String sql = "SELECT * FROM Supplier";
            PreparedStatement pst = DBConnection.getInstance()
                    .getConnection().prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                supplierList.add(new Supplier(
                        rs.getInt("supplier_id"),
                        rs.getString("company_name"),
                        rs.getString("contact_person"),
                        rs.getString("phone"),
                        rs.getString("email"),
                        rs.getString("address")
                ));
            }

            tblSupplier.setItems(supplierList);

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Error loading suppliers!");
        }
    }
    ///////////////////////////////////////////////////////////////////
    @FXML
    void btnAddOnAction(ActionEvent event) {

         if (txtCompanyName.getText().trim().isEmpty()) {
            showAlert("Please enter company name!");
            return;
        }

        try {
            String sql = "INSERT INTO Supplier "
                    + "(company_name, contact_person, phone, email, address) "
                    + "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement pst = DBConnection.getInstance()
                    .getConnection().prepareStatement(sql);

            pst.setString(1, txtCompanyName.getText().trim());
            pst.setString(2, txtContactPerson.getText().trim());
            pst.setString(3, txtPhone.getText().trim());
            pst.setString(4, txtEmail.getText().trim());
            pst.setString(5, txtAddress.getText().trim());

            pst.executeUpdate();

            showAlert("Supplier Added Successfully!");
            loadSuppliers();
            clearFields();

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Error adding supplier!");
        }
    }
////////////////////////////////////////////////////////////////////
    @FXML
    void btnClearOnAction(ActionEvent event) {

        clearFields();
        loadSuppliers();
    }
////////////////////////////////////////////////////////////////////
    @FXML
    void btnDeleteOnAction(ActionEvent event) {

        if (txtSupplierId.getText().isEmpty()) {
            showAlert("Please select a supplier!");
            return;
        }

        try {
            String sql = "DELETE FROM Supplier WHERE supplier_id=?";
            PreparedStatement pst = DBConnection.getInstance()
                    .getConnection().prepareStatement(sql);

            pst.setInt(1, Integer.parseInt(txtSupplierId.getText()));
            pst.executeUpdate();

            showAlert("Supplier Deleted Successfully!");
            loadSuppliers();
            clearFields();

        } catch (SQLException | NumberFormatException e) {
            e.printStackTrace();
            showAlert("Unable to delete supplier!");
        }
    }
////////////////////////////////////////////////////////////////////
    @FXML
    void btnSearchOnAction(ActionEvent event) {
   try {
            String sql = "SELECT * FROM Supplier WHERE company_name LIKE ?";
            PreparedStatement pst = DBConnection.getInstance()
                    .getConnection().prepareStatement(sql);

            pst.setString(1, "%" + txtCompanyName.getText().trim() + "%");
            ResultSet rs = pst.executeQuery();

            supplierList.clear();

            while (rs.next()) {
                supplierList.add(new Supplier(
                        rs.getInt("supplier_id"),
                        rs.getString("company_name"),
                        rs.getString("contact_person"),
                        rs.getString("phone"),
                        rs.getString("email"),
                        rs.getString("address")
                ));
            }

            tblSupplier.setItems(supplierList);

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Error searching supplier!");
        }
    }
//////////////////////////////////////////////////////////////////////
    @FXML
    void btnUpdateOnAction(ActionEvent event) {

        if (txtSupplierId.getText().isEmpty()) {
            showAlert("Please select a supplier!");
            return;
        }

        try {
            String sql = "UPDATE Supplier SET company_name=?, contact_person=?, "
                    + "phone=?, email=?, address=? WHERE supplier_id=?";

            PreparedStatement pst = DBConnection.getInstance()
                    .getConnection().prepareStatement(sql);

            pst.setString(1, txtCompanyName.getText().trim());
            pst.setString(2, txtContactPerson.getText().trim());
            pst.setString(3, txtPhone.getText().trim());
            pst.setString(4, txtEmail.getText().trim());
            pst.setString(5, txtAddress.getText().trim());
            pst.setInt(6, Integer.parseInt(txtSupplierId.getText()));

            pst.executeUpdate();

            showAlert("Supplier Updated Successfully!");
            loadSuppliers();
            clearFields();

        } catch (SQLException | NumberFormatException e) {
            e.printStackTrace();
            showAlert("Error updating supplier!");
        }
    }
      private void clearFields() {
        txtSupplierId.clear();
        txtCompanyName.clear();
        txtContactPerson.clear();
        txtPhone.clear();
        txtEmail.clear();
        txtAddress.clear();
        tblSupplier.getSelectionModel().clearSelection();
    }

    private void showAlert(String message) {
        new Alert(Alert.AlertType.INFORMATION, message).showAndWait();
    }
}
