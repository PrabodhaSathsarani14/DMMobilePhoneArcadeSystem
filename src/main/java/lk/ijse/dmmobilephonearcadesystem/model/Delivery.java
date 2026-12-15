
package lk.ijse.dmmobilephonearcadesystem.model;

import java.time.LocalDate;


public class Delivery {
    private int delivery_id;
    private int order_id;
    private int driver_user_id;
    private String delivery_address;
    private String status;
    private LocalDate delivery_date;

    public Delivery() {
    }

    public Delivery(int delivery_id, int order_id, int driver_user_id, String delivery_address, String status, LocalDate delivery_date) {
        this.delivery_id = delivery_id;
        this.order_id = order_id;
        this.driver_user_id = driver_user_id;
        this.delivery_address = delivery_address;
        this.status = status;
        this.delivery_date = delivery_date;
    }

    public int getDelivery_id() {
        return delivery_id;
    }

    public void setDelivery_id(int delivery_id) {
        this.delivery_id = delivery_id;
    }

    public int getOrder_id() {
        return order_id;
    }

    public void setOrder_id(int order_id) {
        this.order_id = order_id;
    }

    public int getDriver_user_id() {
        return driver_user_id;
    }

    public void setDriver_user_id(int driver_user_id) {
        this.driver_user_id = driver_user_id;
    }

    public String getDelivery_address() {
        return delivery_address;
    }

    public void setDelivery_address(String delivery_address) {
        this.delivery_address = delivery_address;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getDelivery_date() {
        return delivery_date;
    }

    public void setDelivery_date(LocalDate delivery_date) {
        this.delivery_date = delivery_date;
    }

    @Override
    public String toString() {
        return "Delivery{" + "delivery_id=" + delivery_id + ", order_id=" + order_id + ", driver_user_id=" + driver_user_id + ", delivery_address=" + delivery_address + ", status=" + status + ", delivery_date=" + delivery_date + '}';
    }

    
}
