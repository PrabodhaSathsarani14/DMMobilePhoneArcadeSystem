
package lk.ijse.dmmobilephonearcadesystem.model;

public class PurchaseOrderItem {
    private int po_item_id;
    private int po_id;
    private int product_id;
    private int quantity;
    private double unit_price;

    public PurchaseOrderItem() {
    }

    public PurchaseOrderItem(int po_item_id, int po_id, int product_id, int quantity, double unit_price) {
        this.po_item_id = po_item_id;
        this.po_id = po_id;
        this.product_id = product_id;
        this.quantity = quantity;
        this.unit_price = unit_price;
    }

    public int getPo_item_id() {
        return po_item_id;
    }

    public void setPo_item_id(int po_item_id) {
        this.po_item_id = po_item_id;
    }

    public int getPo_id() {
        return po_id;
    }

    public void setPo_id(int po_id) {
        this.po_id = po_id;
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

    public double getUnit_price() {
        return unit_price;
    }

    public void setUnit_price(double unit_price) {
        this.unit_price = unit_price;
    }

    @Override
    public String toString() {
        return "PurchaseOrderItem{" + "po_item_id=" + po_item_id + ", po_id=" + po_id + ", product_id=" + product_id + ", quantity=" + quantity + ", unit_price=" + unit_price + '}';
    }
    
    

}
