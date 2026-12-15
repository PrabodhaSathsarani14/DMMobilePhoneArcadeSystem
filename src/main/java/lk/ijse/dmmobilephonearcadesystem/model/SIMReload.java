package lk.ijse.dmmobilephonearcadesystem.model;

import java.time.LocalDateTime;


public class SIMReload {
    private int txn_id;
    private String provider_name;
    private String txn_type;
    private double amount;
    private LocalDateTime txn_date;
    private int user_id;

    public SIMReload() {
    }

    public SIMReload(int txn_id, String provider_name, String txn_type, double amount, LocalDateTime txn_date, int user_id) {
        this.txn_id = txn_id;
        this.provider_name = provider_name;
        this.txn_type = txn_type;
        this.amount = amount;
        this.txn_date = txn_date;
        this.user_id = user_id;
    }

    public int getTxn_id() {
        return txn_id;
    }

    public void setTxn_id(int txn_id) {
        this.txn_id = txn_id;
    }

    public String getProvider_name() {
        return provider_name;
    }

    public void setProvider_name(String provider_name) {
        this.provider_name = provider_name;
    }

    public String getTxn_type() {
        return txn_type;
    }

    public void setTxn_type(String txn_type) {
        this.txn_type = txn_type;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDateTime getTxn_date() {
        return txn_date;
    }

    public void setTxn_date(LocalDateTime txn_date) {
        this.txn_date = txn_date;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    @Override
    public String toString() {
        return "SIMReload{" + "txn_id=" + txn_id + ", provider_name=" + provider_name + ", txn_type=" + txn_type + ", amount=" + amount + ", txn_date=" + txn_date + ", user_id=" + user_id + '}';
    }
    
    
}
