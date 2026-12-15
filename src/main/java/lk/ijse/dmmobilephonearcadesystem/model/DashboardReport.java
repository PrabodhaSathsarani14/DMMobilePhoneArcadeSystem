package lk.ijse.dmmobilephonearcadesystem.model;

import java.sql.Date;


public class DashboardReport {
    private int report_id;
    private Date date;

    public DashboardReport() {
    }

    public DashboardReport(int report_id, Date date) {
        this.report_id = report_id;
        this.date = date;
    }

    public int getReport_id() {
        return report_id;
    }

    public void setReport_id(int report_id) {
        this.report_id = report_id;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "DashboardReport{" + "report_id=" + report_id + ", date=" + date + '}';
    }
    
    
}
