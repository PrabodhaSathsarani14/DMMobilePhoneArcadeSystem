package lk.ijse.dmmobilephonearcadesystem.controller;

import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.image.ImageView;
import lk.ijse.dmmobilephonearcadesystem.db.DBConnection;
import java.util.HashMap;
import java.util.Map;
import java.sql.ResultSet;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.stage.FileChooser;
import lk.ijse.dmmobilephonearcadesystem.model.Product;
public class ProductController {
  
     @FXML
    private Button btnAdd;

    @FXML
    private Button btnBrowseImage;

    @FXML
    private Button btnClear;

    @FXML
    private Button btnClearImage;

    @FXML
    private Button btnDelete;

    @FXML
    private Button btnSearch;

    @FXML
    private Button btnUpdate;

    @FXML
    private Button btnView;

    @FXML
    private ComboBox<String> cmbCategory;

    @FXML
    private TableColumn<Product, String> colBrand;

    @FXML
    private TableColumn<Product, Integer> colCategory;

    @FXML
    private TableColumn<Product, String> colModel;

    @FXML
    private TableColumn<Product, Integer> colProductId;

    @FXML
    private TableColumn<Product, String> colProductName;
 
    @FXML
    private TableColumn<Product, String> colWarrantyPeriod;

    @FXML
    private ImageView imgProduct;

    @FXML
    private TableView<Product> tblProduct;

    @FXML
    private TextField txtBrand;
 
    @FXML
    private TextField txtModel;

    @FXML
    private TextField txtProductId;

    @FXML
    private TextField txtProductName;

    @FXML
    private TextField txtWarrantyPeriod;
   
    private Map<String, Integer> categoryMap = new HashMap<>();
    private File selectedImageFile;
////////////////////////////////////////////////////////
    @FXML
    void btnAddOnAction(ActionEvent event) {

   try {
        String sql = "INSERT INTO Product "
                + "(category_id, product_name, brand, model, warranty_period) "
                + "VALUES (?, ?, ?, ?, ?)";

        PreparedStatement pstm = DBConnection.getInstance()
                .getConnection().prepareStatement(sql);

        pstm.setInt(1, categoryMap.get(cmbCategory.getValue()));
        pstm.setString(2, txtProductName.getText());
        pstm.setString(3, txtBrand.getText());
        pstm.setString(4, txtModel.getText());
        pstm.setString(5, txtWarrantyPeriod.getText());

        pstm.executeUpdate();
        loadProducts();
        System.out.println("Product Added Successfully!");

    } catch (Exception e) {
        e.printStackTrace();
    }
    }

    //////////////////////////////////////////////////
    @FXML
    void btnBrowseImageOnAction(ActionEvent event) {

    FileChooser fileChooser = new FileChooser();

    fileChooser.setTitle("Select Product Image");

    fileChooser.getExtensionFilters().add(
        new FileChooser.ExtensionFilter(
            "Image Files", "*.png", "*.jpg", "*.jpeg"
        )
    );

    selectedImageFile = fileChooser.showOpenDialog(
        imgProduct.getScene().getWindow()
    );

    if (selectedImageFile != null) {
        Image image = new Image(selectedImageFile.toURI().toString());
        imgProduct.setImage(image);
    }
    }
    
////////////////////////////////////////////////////////////////
    @FXML
    void btnClearImageOnAction(ActionEvent event) {

    imgProduct.setImage(null);
    selectedImageFile = null;
    }
    
/////////////////////////////////////////////////////////
    @FXML
    void btnClearOnAction(ActionEvent event) {

        
    txtProductId.clear();
    txtProductName.clear();
    txtBrand.clear();
    txtModel.clear();
    txtWarrantyPeriod.clear();
    cmbCategory.setValue(null);

    
    //cmbCategory.getSelectionModel().clearSelection();
    }
    
//////////////////////////////////////////////////////////////
    @FXML
    void btnDeleteOnAction(ActionEvent event) {
    
        
    if (txtProductId.getText().isEmpty()) {
    System.out.println("Please select a Product!");
    return;
   }
          try {
        String sql = "DELETE FROM Product WHERE product_id=?";
        PreparedStatement pstm = DBConnection.getInstance()
                .getConnection().prepareStatement(sql);

        pstm.setInt(1, Integer.parseInt(txtProductId.getText()));
        pstm.executeUpdate();

        loadProducts();
        btnClearOnAction(event);

        System.out.println("Product Deleted Successfully!");

    } catch (Exception e) {
        e.printStackTrace();
    }
    }
/////////////////////////////////////////////////////////////
    @FXML
    void btnSearchOnAction(ActionEvent event) {

         try {
        String sql = "SELECT * FROM Product WHERE product_name LIKE ?";
        PreparedStatement pstm = DBConnection.getInstance()
                .getConnection().prepareStatement(sql);

        pstm.setString(1, "%" + txtProductName.getText() + "%");

        ResultSet rs = pstm.executeQuery();
        ObservableList<Product> list = FXCollections.observableArrayList();

        while (rs.next()) {
            list.add(new Product(
                rs.getInt("product_id"),
                rs.getInt("category_id"),
                rs.getString("product_name"),
                rs.getString("brand"),
                rs.getString("model"),
                rs.getString("warranty_period")
            ));
        }

        tblProduct.setItems(list);

    } catch (SQLException e) {
        e.printStackTrace();
    }
    }
//////////////////////////////////////////////////////////
    @FXML
    void btnUpdateOnAction(ActionEvent event) {
 try {
        String sql = "UPDATE Product SET category_id=?, product_name=?, "
                + "brand=?, model=?, warranty_period=? WHERE product_id=?";

        PreparedStatement pstm = DBConnection.getInstance()
                .getConnection().prepareStatement(sql);

        pstm.setInt(1, categoryMap.get(cmbCategory.getValue()));
        pstm.setString(2, txtProductName.getText());
        pstm.setString(3, txtBrand.getText());
        pstm.setString(4, txtModel.getText());
        pstm.setString(5, txtWarrantyPeriod.getText());
        pstm.setInt(6, Integer.parseInt(txtProductId.getText()));

        pstm.executeUpdate();
        loadProducts();

        System.out.println("Product Updated Successfully!");

    } catch (Exception e) {
        e.printStackTrace();
    }
    }
//////////////////////////////////////////////////////////
    @FXML
    void btnViewOnAction(ActionEvent event) {

    loadProducts();
    System.out.println("Products Loaded Successfully!");
        
    }
///////////////////////////////////////////
    @FXML
    void cmbCategoryOnAction(ActionEvent event) {

    }
 ////////////////////////////////////////////////////////////////   
   @FXML
public void initialize() {
    
     colProductId.setCellValueFactory(new PropertyValueFactory<>("product_id"));
    colProductName.setCellValueFactory(new PropertyValueFactory<>("product_name"));
    colCategory.setCellValueFactory(new PropertyValueFactory<>("category_id"));
    colBrand.setCellValueFactory(new PropertyValueFactory<>("brand"));
    colModel.setCellValueFactory(new PropertyValueFactory<>("model"));
    colWarrantyPeriod.setCellValueFactory(new PropertyValueFactory<>("warranty_period"));

    loadCategories();
    loadProducts();

    ///////             /////              ////////////////          /////////
    
       tblProduct.getSelectionModel().selectedItemProperty().addListener(
        (obs, oldValue, newValue) -> {
            if (newValue != null) {
                txtProductId.setText(String.valueOf(newValue.getProduct_id()));
                txtProductName.setText(newValue.getProduct_name());
                txtBrand.setText(newValue.getBrand());
                txtModel.setText(newValue.getModel());
                txtWarrantyPeriod.setText(newValue.getWarranty_period());
                for (Map.Entry<String, Integer> entry : categoryMap.entrySet()) {
    if (entry.getValue().equals(newValue.getCategory_id())) {
        cmbCategory.setValue(entry.getKey());
        break;
       
                    }
                }
            }
        }
    );
}
/////////////////////////////////////////////////////////////////
private void loadCategories() {

    try {
        String sql = "SELECT category_id, category_name FROM Category";

        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement pstm = connection.prepareStatement(sql);
        ResultSet result = pstm.executeQuery();

        ObservableList<String> categories =
                FXCollections.observableArrayList();

        categoryMap.clear();

        while (result.next()) {
            int categoryId = result.getInt("category_id");
            String categoryName = result.getString("category_name");

            categories.add(categoryName);
            categoryMap.put(categoryName, categoryId);
        }

        cmbCategory.setItems(categories);

        result.close();
        pstm.close();

        System.out.println("Categories Loaded Successfully!");

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
private void loadProducts() {

    try {
        String sql = "SELECT p.product_id, p.category_id, p.product_name, "
                + "c.category_name, p.brand, p.model, p.warranty_period "
                + "FROM Product p "
                + "JOIN Category c ON p.category_id = c.category_id";

        Connection connection = DBConnection.getInstance().getConnection();

        PreparedStatement pstm = connection.prepareStatement(sql);

        ResultSet result = pstm.executeQuery();

        ObservableList<Product> productList =
                FXCollections.observableArrayList();

        while (result.next()) {

            Product product = new Product(
                    result.getInt("product_id"),
                    result.getInt("category_id"),
                    result.getString("product_name"),
                    result.getString("brand"),
                    result.getString("model"),
                    result.getString("warranty_period")
            );

            productList.add(product);
        }

        tblProduct.setItems(productList);

        result.close();
        pstm.close();

        System.out.println("Products Loaded Successfully!");

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
}
