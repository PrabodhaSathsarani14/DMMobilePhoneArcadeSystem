
package lk.ijse.dmmobilephonearcadesystem.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import lk.ijse.dmmobilephonearcadesystem.db.DBConnection;
import lk.ijse.dmmobilephonearcadesystem.model.Product;


public class ProductRepository {
 
    //save Product
     public static boolean saveProduct(Product product) throws SQLException {

        String sql = "INSERT INTO Product "
                + "(category_id, product_name, brand, model, warranty_period) "
                + "VALUES (?, ?, ?, ?, ?)";

        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement pstm = connection.prepareStatement(sql);

        pstm.setInt(1, product.getCategory_id());
        pstm.setString(2, product.getProduct_name());
        pstm.setString(3, product.getBrand());
        pstm.setString(4, product.getModel());
        pstm.setString(5, product.getWarranty_period());

        return pstm.executeUpdate() > 0;
    }

    // Update Product
    public static boolean updateProduct(Product product) throws SQLException {

        String sql = "UPDATE Product SET category_id=?, product_name=?, "
                + "brand=?, model=?, warranty_period=? WHERE product_id=?";

        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement pstm = connection.prepareStatement(sql);

        pstm.setInt(1, product.getCategory_id());
        pstm.setString(2, product.getProduct_name());
        pstm.setString(3, product.getBrand());
        pstm.setString(4, product.getModel());
        pstm.setString(5, product.getWarranty_period());
        pstm.setInt(6, product.getProduct_id());

        return pstm.executeUpdate() > 0;
    }

    // Delete Product
    public static boolean deleteProduct(int productId) throws SQLException {

        String sql = "DELETE FROM Product WHERE product_id=?";

        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement pstm = connection.prepareStatement(sql);

        pstm.setInt(1, productId);

        return pstm.executeUpdate() > 0;
    }

    // Get All Products
    public static ResultSet getAllProducts() throws SQLException {

        String sql = "SELECT * FROM Product";

        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement pstm = connection.prepareStatement(sql);

        return pstm.executeQuery();
    }
}
