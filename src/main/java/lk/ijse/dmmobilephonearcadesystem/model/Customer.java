
package lk.ijse.dmmobilephonearcadesystem.model;


public class Customer {
    private int customer_id;
    private String name;
    private String customer_type;
    private String phone;
    private String email;
    private String address;

    public Customer() {
    }

    public Customer(int customer_id, String name, String customer_type, String phone, String email, String address) {
        this.customer_id = customer_id;
        this.name = name;
        this.customer_type = customer_type;
        this.phone = phone;
        this.email = email;
        this.address = address;
    }

    public int getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(int customer_id) {
        this.customer_id = customer_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCustomer_type() {
        return customer_type;
    }

    public void setCustomer_type(String customer_type) {
        this.customer_type = customer_type;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Customer{" + "customer_id=" + customer_id + ", name=" + name + ", customer_type=" + customer_type + ", phone=" + phone + ", email=" + email + ", address=" + address + '}';
    }

    
}
