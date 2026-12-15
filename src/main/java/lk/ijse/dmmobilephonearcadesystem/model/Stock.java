
package lk.ijse.dmmobilephonearcadesystem.model;


public class Stock {
    private int stock_id;
    private int product_id;
    private int quantity;

    public Stock() {
    }

    public Stock(int stock_id, int product_id, int quantity) {
        this.stock_id = stock_id;
        this.product_id = product_id;
        this.quantity = quantity;
    }

    public int getStock_id() {
        return stock_id;
    }

    public void setStock_id(int stock_id) {
        this.stock_id = stock_id;
    }

    public int getProduct_id() {
        return product_id;
    }

    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Stock{" + "stock_id=" + stock_id + ", product_id=" + product_id + ", quantity=" + quantity + '}';
    }
    
    
}
    