
package lk.ijse.dmmobilephonearcadesystem.model;


public class Product {
    private int product_id;
    private int category_id;
    private String product_name;
    private String brand;
    private String model;
    private String warranty_period;

    public Product() {
    }

    public Product(int product_id, int category_id, String product_name, String brand, String model, String warranty_period) {
        this.product_id = product_id;
        this.category_id = category_id;
        this.product_name = product_name;
        this.brand = brand;
        this.model = model;
        this.warranty_period = warranty_period;
    }

    public int getProduct_id() {
        return product_id;
    }

    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }

    public int getCategory_id() {
        return category_id;
    }

    public void setCategory_id(int category_id) {
        this.category_id = category_id;
    }

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getWarranty_period() {
        return warranty_period;
    }

    public void setWarranty_period(String warranty_period) {
        this.warranty_period = warranty_period;
    }

    @Override
    public String toString() {
        return "Product{" + "product_id=" + product_id + ", category_id=" + category_id + ", product_name=" + product_name + ", brand=" + brand + ", model=" + model + ", warranty_period=" + warranty_period + '}';
    }
    
    
}
