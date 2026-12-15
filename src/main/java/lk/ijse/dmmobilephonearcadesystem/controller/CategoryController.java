package lk.ijse.dmmobilephonearcadesystem.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import lk.ijse.dmmobilephonearcadesystem.db.DBConnection;
import lk.ijse.dmmobilephonearcadesystem.model.Category;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class CategoryController {
 
    @FXML
    private Button btnAddCategory;

    @FXML
    private Button btnBrowseImage;

    @FXML
    private Button btnClearCategory;

    @FXML
    private Button btnClearImage;

    @FXML
    private Button btnDeleteCategory;

    @FXML
    private Button btnSearchCategory;

    @FXML
    private Button btnUpdateCategory;

    @FXML
    private TableColumn<Category, Integer> colCategoryId;

    @FXML
    private TableColumn<Category, String> colCategoryName;

    @FXML
    private TableColumn<Category, String> colDescription;

    @FXML
    private ImageView imgCategory;

    @FXML
    private TableView<Category> tblCategory;

    @FXML
    private TextField txtCategoryId;

    @FXML
    private TextField txtCategoryName;

    @FXML
    private TextArea txtDescription;

    private File selectedImageFile;
    private ObservableList<Category> categoryList = FXCollections.observableArrayList();
            
   ////////////////////////////////////////////////////// 
    @FXML
    void btnAddCategoryOnAction(ActionEvent event) {
   if (txtCategoryName.getText().trim().isEmpty()) {
        showAlert("Please enter category name!");
        return;
    }

    try {
        String sql = "INSERT INTO Category (category_name, description) VALUES (?, ?)";

        PreparedStatement pst = DBConnection.getInstance()
                .getConnection().prepareStatement(sql);

        pst.setString(1, txtCategoryName.getText().trim());
        pst.setString(2, txtDescription.getText().trim());

        pst.executeUpdate();

        showAlert("Category Added Successfully!");
        loadCategories();
        clearFields();

    } catch (SQLException e) {
        e.printStackTrace();
        showAlert("Error adding category!");
    }

    }
/////////////////////////////////////////////////////////////
    @FXML
    void btnBrowseImageOnAction(ActionEvent event) {


    FileChooser fc = new FileChooser();
    fc.setTitle("Select Category Image");
    fc.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg"));

    selectedImageFile = fc.showOpenDialog(imgCategory.getScene().getWindow());

    if (selectedImageFile != null) {
        imgCategory.setImage(new Image(selectedImageFile.toURI().toString()));
    }
    }
////////////////////////////////////////////////////////////////
    @FXML
    void btnClearCategoryOnAction(ActionEvent event) {

        clearFields();
        loadCategories();
    }
////////////////////////////////////////////////////////////////
    @FXML
    void btnClearImageOnAction(ActionEvent event) {

        imgCategory.setImage(null);
        selectedImageFile = null;
    }
    ////////////////////////////////////////////////////////////
     private void clearFields() {

        txtCategoryId.clear();
        txtCategoryName.clear();
        txtDescription.clear();

        imgCategory.setImage(null);
        selectedImageFile = null;

        tblCategory.getSelectionModel().clearSelection();
    }
////////////////////////////////////////////////////////////////
    @FXML
    void btnDeleteCategoryOnAction(ActionEvent event) {

    if (txtCategoryId.getText().isEmpty()) {
        showAlert("Please select a category!");
        return;
    }

    try {
        String sql = "DELETE FROM Category WHERE category_id=?";

        PreparedStatement pst = DBConnection.getInstance()
                .getConnection().prepareStatement(sql);

        pst.setInt(1, Integer.parseInt(txtCategoryId.getText()));
        pst.executeUpdate();

        showAlert("Category Deleted Successfully!");
        loadCategories();
        clearFields();

    } catch (SQLException | NumberFormatException e) {
        showAlert("Unable to delete category!");
        e.printStackTrace();
    }
    }
/////////////////////////////////////////////////////////////////
    @FXML
    void btnSearchCategoryOnAction(ActionEvent event) {

      try {
        String sql = "SELECT * FROM Category WHERE category_name LIKE ?";

        PreparedStatement pst = DBConnection.getInstance()
                .getConnection().prepareStatement(sql);

        pst.setString(1, "%" + txtCategoryName.getText().trim() + "%");

        ResultSet rs = pst.executeQuery();
        categoryList.clear();

        while (rs.next()) {
            categoryList.add(new Category(
                    rs.getInt("category_id"),
                    rs.getString("category_name"),
                    rs.getString("description")
            ));
        }

        tblCategory.setItems(categoryList);

    } catch (SQLException e) {
        showAlert("Error searching category!");
        e.printStackTrace();
    }
    }
//////////////////////////////////////////////////////////////////
  @FXML
void btnUpdateCategoryOnAction(ActionEvent event) {

    if (txtCategoryId.getText().isEmpty() || txtCategoryName.getText().trim().isEmpty()) {
        showAlert("Please select a category and enter category name!");
        return;
    }

    try (PreparedStatement pst = DBConnection.getInstance().getConnection()
            .prepareStatement("UPDATE Category SET category_name=?, description=? WHERE category_id=?")) {

        pst.setString(1, txtCategoryName.getText().trim());
        pst.setString(2, txtDescription.getText().trim());
        pst.setInt(3, Integer.parseInt(txtCategoryId.getText()));
        pst.executeUpdate();

        showAlert("Category Updated Successfully!");
        loadCategories();
        clearFields();

    } catch (SQLException | NumberFormatException e) {
        e.printStackTrace();
        showAlert("Error updating category!");
    }
}
  /////////////////////////////////////////////////////////////////  
     @FXML
    public void initialize() {

    colCategoryId.setCellValueFactory(new PropertyValueFactory<>("category_id"));
    colCategoryName.setCellValueFactory(new PropertyValueFactory<>("category_name"));
    colDescription.setCellValueFactory(new PropertyValueFactory<>("description"));

    loadCategories();

    tblCategory.getSelectionModel().selectedItemProperty()
            .addListener((obs, oldVal, newVal) -> {
                if (newVal != null) {
                    txtCategoryId.setText(String.valueOf(newVal.getCategory_id()));
                    txtCategoryName.setText(newVal.getCategory_name());
                    txtDescription.setText(newVal.getDescription());
                }
            });
    }
///////////////////////////////////////////////////////////////////
  private void loadCategories() {

    categoryList.clear();

    try {
        String sql = "SELECT * FROM Category";
        PreparedStatement pst = DBConnection.getInstance()
                .getConnection().prepareStatement(sql);

        ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            categoryList.add(new Category(
                    rs.getInt("category_id"),
                    rs.getString("category_name"),
                    rs.getString("description")
            ));
        }

        tblCategory.setItems(categoryList);

    } catch (SQLException e) {
        showAlert("Error loading categories!");
        e.printStackTrace();
    }
    }
  //////////////////////////////////////////////////////////////////
  private void showAlert(String message) {

    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    alert.setContentText(message);
    alert.showAndWait();
    } 
}

