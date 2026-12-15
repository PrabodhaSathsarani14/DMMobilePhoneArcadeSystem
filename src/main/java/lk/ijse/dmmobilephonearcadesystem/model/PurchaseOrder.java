package lk.ijse.dmmobilephonearcadesystem.model;

import java.time.LocalDate;


public class PurchaseOrder {
    private int po_id;
    private int supplier_id;
    private LocalDate order_date;
    private double total_amount;
    private String status;

    public PurchaseOrder() {
    }

    public PurchaseOrder(int po_id, int supplier_id, LocalDate order_date, double total_amount, String status) {
        this.po_id = po_id;
        this.supplier_id = supplier_id;
        this.order_date = order_date;
        this.total_amount = total_amount;
        this.status = status;
    }

    public int getPo_id() {
        return po_id;
    }

    public void setPo_id(int po_id) {
        this.po_id = po_id;
    }

    public int getSupplier_id() {
        return supplier_id;
    }

    public void setSupplier_id(int supplier_id) {
        this.supplier_id = supplier_id;
    }

    public LocalDate getOrder_date() {
        return order_date;
    }

    public void setOrder_date(LocalDate order_date) {
        this.order_date = order_date;
    }

    public double getTotal_amount() {
        return total_amount;
    }

    public void setTotal_amount(double total_amount) {
        this.total_amount = total_amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "PurchaseOrder{" + "po_id=" + po_id + ", supplier_id=" + supplier_id + ", order_date=" + order_date + ", total_amount=" + total_amount + ", status=" + status + '}';
    }
    
}
 