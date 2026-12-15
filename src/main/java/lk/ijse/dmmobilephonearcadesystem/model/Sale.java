 package lk.ijse.dmmobilephonearcadesystem.model;

import java.time.LocalDateTime;


public class Sale {
    private int order_id;
    private int customer_id;
    private int user_id;
    private LocalDateTime order_date;
    private String sale_type;
    private double net_amount;
    private double discount_amount;

    public Sale() {
    }

    public Sale(int order_id, int customer_id, int user_id, LocalDateTime order_date, String sale_type, double net_amount, double discount_amount) {
        this.order_id = order_id;
        this.customer_id = customer_id;
        this.user_id = user_id;
        this.order_date = order_date;
        this.sale_type = sale_type;
        this.net_amount = net_amount;
        this.discount_amount = discount_amount;
    }

    public int getOrder_id() {
        return order_id;
    }

    public void setOrder_id(int order_id) {
        this.order_id = order_id;
    }

    public int getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(int customer_id) {
        this.customer_id = customer_id;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public LocalDateTime getOrder_date() {
        return order_date;
    }

    public void setOrder_date(LocalDateTime order_date) {
        this.order_date = order_date;
    }

    public String getSale_type() {
        return sale_type;
    }

    public void setSale_type(String sale_type) {
        this.sale_type = sale_type;
    }

    public double getNet_amount() {
        return net_amount;
    }

    public void setNet_amount(double net_amount) {
        this.net_amount = net_amount;
    }

    public double getDiscount_amount() {
        return discount_amount;
    }

    public void setDiscount_amount(double discount_amount) {
        this.discount_amount = discount_amount;
    }

    @Override
    public String toString() {
        return "Sale{" + "order_id=" + order_id + ", customer_id=" + customer_id + ", user_id=" + user_id + ", order_date=" + order_date + ", sale_type=" + sale_type + ", net_amount=" + net_amount + ", discount_amount=" + discount_amount + '}';
    }

    
}
