package lk.ijse.dmmobilephonearcadesystem.model;

public class SaleItem {
   private int order_item_id;
    private int order_id;
    private int stock_id;
    private int quantity;
    private double unit_price;
    private double line_total; 

    public SaleItem() {
    }

    public SaleItem(int order_item_id, int order_id, int stock_id, int quantity, double unit_price, double line_total) {
        this.order_item_id = order_item_id;
        this.order_id = order_id;
        this.stock_id = stock_id;
        this.quantity = quantity;
        this.unit_price = unit_price;
        this.line_total = line_total;
    }

    public int getOrder_item_id() {
        return order_item_id;
    }

    public void setOrder_item_id(int order_item_id) {
        this.order_item_id = order_item_id;
    }

    public int getOrder_id() {
        return order_id;
    }

    public void setOrder_id(int order_id) {
        this.order_id = order_id;
    }

    public int getStock_id() {
        return stock_id;
    }

    public void setStock_id(int stock_id) {
        this.stock_id = stock_id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getUnit_price() {
        return unit_price;
    }

    public void setUnit_price(double unit_price) {
        this.unit_price = unit_price;
    }

    public double getLine_total() {
        return line_total;
    }

    public void setLine_total(double line_total) {
        this.line_total = line_total;
    }

    @Override
    public String toString() {
        return "SaleItem{" + "order_item_id=" + order_item_id + ", order_id=" + order_id + ", stock_id=" + stock_id + ", quantity=" + quantity + ", unit_price=" + unit_price + ", line_total=" + line_total + '}';
    }
    
    
}
