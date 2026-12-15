
package lk.ijse.dmmobilephonearcadesystem.model;

import java.time.LocalDate;

public class Warranty {
    private int warranty_id;
    private int order_item_id;
    private String serial_or_imei;
    private LocalDate start_date;
    private LocalDate end_date;
    private String status;

    public Warranty() {
    }

    public Warranty(int warranty_id, int order_item_id, String serial_or_imei, LocalDate start_date, LocalDate end_date, String status) {
        this.warranty_id = warranty_id;
        this.order_item_id = order_item_id;
        this.serial_or_imei = serial_or_imei;
        this.start_date = start_date;
        this.end_date = end_date;
        this.status = status;
    }

    public int getWarranty_id() {
        return warranty_id;
    }

    public void setWarranty_id(int warranty_id) {
        this.warranty_id = warranty_id;
    }

    public int getOrder_item_id() {
        return order_item_id;
    }

    public void setOrder_item_id(int order_item_id) {
        this.order_item_id = order_item_id;
    }

    public String getSerial_or_imei() {
        return serial_or_imei;
    }

    public void setSerial_or_imei(String serial_or_imei) {
        this.serial_or_imei = serial_or_imei;
    }

    public LocalDate getStart_date() {
        return start_date;
    }

    public void setStart_date(LocalDate start_date) {
        this.start_date = start_date;
    }

    public LocalDate getEnd_date() {
        return end_date;
    }

    public void setEnd_date(LocalDate end_date) {
        this.end_date = end_date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Warranty{" + "warranty_id=" + warranty_id + ", order_item_id=" + order_item_id + ", serial_or_imei=" + serial_or_imei + ", start_date=" + start_date + ", end_date=" + end_date + ", status=" + status + '}';
    }

    
}
