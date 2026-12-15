package lk.ijse.dmmobilephonearcadesystem.model;

public class Supplier {
    private int supplier_id;
    private String company_name;
    private String contact_person;
    private String phone;
    private String email;
    private String address;

    public Supplier() {
    }

    public Supplier(int supplier_id, String company_name, String contact_person, String phone, String email, String address) {
        this.supplier_id = supplier_id;
        this.company_name = company_name;
        this.contact_person = contact_person;
        this.phone = phone;
        this.email = email;
        this.address = address;
    }

    public int getSupplier_id() {
        return supplier_id;
    }

    public void setSupplier_id(int supplier_id) {
        this.supplier_id = supplier_id;
    }

    public String getCompany_name() {
        return company_name;
    }

    public void setCompany_name(String company_name) {
        this.company_name = company_name;
    }

    public String getContact_person() {
        return contact_person;
    }

    public void setContact_person(String contact_person) {
        this.contact_person = contact_person;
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
        return "Supplier{" + "supplier_id=" + supplier_id + ", company_name=" + company_name + ", contact_person=" + contact_person + ", phone=" + phone + ", email=" + email + ", address=" + address + '}';
    }

    
}
