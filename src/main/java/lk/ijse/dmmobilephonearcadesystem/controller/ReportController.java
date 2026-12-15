package lk.ijse.dmmobilephonearcadesystem.controller;


import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.print.PrinterJob;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.dmmobilephonearcadesystem.db.DBConnection;
import lk.ijse.dmmobilephonearcadesystem.model.DashboardReport;
import java.awt.Desktop;
import java.io.File;
import java.sql.Connection;
import lk.ijse.dmmobilephonearcadesystem.report.JasperReportService;

public class ReportController {
     @FXML
    private Label btnAdd;

    @FXML
    private Label btnClear;

    @FXML
    private Label btnDelete;

    @FXML
    private Label btnPrint;

    @FXML
    private Label btnSearch;

    @FXML
    private Label btnUpdate;

    @FXML
    private Label btnView;

    @FXML
    private TableColumn<DashboardReport, String> colDate;

    @FXML
    private TableColumn<DashboardReport, Integer> colReportId;

    @FXML
    private DatePicker dpDate;

    @FXML
    private TableView<DashboardReport> tblReport;

    @FXML
    private TextField txtReportId;
    
    @FXML
    void initialize() {
        colReportId.setCellValueFactory(new PropertyValueFactory<>("report_id"));
colDate.setCellValueFactory(data ->
    new javafx.beans.property.SimpleStringProperty(
        data.getValue().getDate().toString()
    )
);
        loadTable();
    

    tblReport.getSelectionModel().selectedItemProperty().addListener(
        (obs, oldVal, newVal) -> {
            if (newVal != null) {
                txtReportId.setText(String.valueOf(newVal.getReport_id()));
                dpDate.setValue(newVal.getDate().toLocalDate());
            }
        });
    }
/////////////////////////////////////////////////////////////////////////
   @FXML
   void btnAddOnAction(MouseEvent event) {

    if (dpDate.getValue() == null) {
        showAlert("Please Select a Date!");
        return;
    }

    try {
        String sql = "INSERT INTO DashboardReport (date) VALUES (?)";

        PreparedStatement p = DBConnection.getInstance()
                .getConnection().prepareStatement(sql);

        p.setDate(1, java.sql.Date.valueOf(dpDate.getValue()));

        p.executeUpdate();

        showAlert("Report Added Successfully!");
        loadTable();

    } catch (Exception e) {
        e.printStackTrace();
        showAlert("Failed to Add Report!");
    }
}
//////////////////////////////////////////////////////////////////////////
    @FXML
    void btnClearOnAction(MouseEvent event) {
     txtReportId.clear();
        dpDate.setValue(null);
        tblReport.getSelectionModel().clearSelection();
    }
///////////////////////////////////////////////////////////////////////////
    @FXML
    void btnDeleteOnAction(MouseEvent event) {
    if (txtReportId.getText().isBlank()) {
    showAlert("Please select a report!");
    return;
}    
      try {
            String sql = "DELETE FROM DashboardReport WHERE report_id = ?";

            PreparedStatement pstm = DBConnection.getInstance().getConnection().prepareStatement(sql);

            pstm.setInt(1, Integer.parseInt(txtReportId.getText()));

            pstm.executeUpdate();

            showAlert("Report Deleted Successfully!");
            loadTable();
            btnClearOnAction(event);

        } catch (Exception e) {
            showAlert("Report Delete Failed!");
            e.printStackTrace();
        }
    }
///////////////////////////////////////////////////////////////////////////
    @FXML
    void btnPrintOnAction(MouseEvent event) {
     PrinterJob job = PrinterJob.createPrinterJob();

        if (job != null && job.showPrintDialog(tblReport.getScene().getWindow())) {
            boolean success = job.printPage(tblReport);

            if (success) {
                job.endJob();
                showAlert("Report Printed Successfully!");
            } else {
                showAlert("Print Failed!");
            }
        }
    }
//////////////////////////////////////////////////////////////////////////
    @FXML
    void btnSearchOnAction(MouseEvent event) {
    if (txtReportId.getText().isBlank()) {
    showAlert("Please enter Report ID!");
    return;
}    
     try {
            String sql = "SELECT * FROM DashboardReport WHERE report_id = ?";

            PreparedStatement pstm = DBConnection.getInstance().getConnection().prepareStatement(sql);

            pstm.setInt(1, Integer.parseInt(txtReportId.getText()));

            ResultSet r = pstm.executeQuery();

            if (r.next()) {
                dpDate.setValue(r.getDate("date").toLocalDate());
            } else {
                showAlert("Report Not Found!");
            }

        } catch (Exception e) {
            showAlert("Report Search Failed!");
            e.printStackTrace();
        }
    }
///////////////////////////////////////////////////////////////////////////
    @FXML
    void btnUpdateOnAction(MouseEvent event) {
    if (txtReportId.getText().isBlank() || dpDate.getValue() == null) {
    showAlert("Please enter Report ID and Date!");
    return;
}    
    try {
            String sql = "UPDATE DashboardReport SET date = ? WHERE report_id = ?";

            PreparedStatement pstm = DBConnection.getInstance().getConnection().prepareStatement(sql);

            pstm.setDate(1, Date.valueOf(dpDate.getValue()));
            pstm.setInt(2, Integer.parseInt(txtReportId.getText()));

            pstm.executeUpdate();

            showAlert("Report Updated Successfully!");
            loadTable();
            btnClearOnAction(event);

        } catch (Exception e) {
            showAlert("Report Update Failed!");
            e.printStackTrace();
        }
    }
////////////////////////////////////////////////////////////////////////////
    @FXML
    void btnViewOnAction(MouseEvent event) {
         loadTable();

    }
private void loadTable() {
    try {
        String sql = "SELECT * FROM DashboardReport";

        ResultSet r = DBConnection.getInstance()
                .getConnection()
                .createStatement().executeQuery(sql);

        ObservableList<DashboardReport> list = FXCollections.observableArrayList();

        while (r.next()) {
            list.add(new DashboardReport(
                    r.getInt("report_id"),
                    r.getDate("date")
            ));
        }

        colReportId.setCellValueFactory(new PropertyValueFactory<>("report_id"));
        colDate.setCellValueFactory(data ->
    new javafx.beans.property.SimpleStringProperty(
        data.getValue().getDate().toString()
    )
);
        tblReport.setItems(list);
        tblReport.refresh();
System.out.println("Report Count: " + list.size());
System.out.println("Report Data: " + list);
    } catch (Exception e) {
        e.printStackTrace();
    }
}

@FXML
void salesReportOnAction(MouseEvent event) {
    generateReport("SalesReport");
}

@FXML
void stockReportOnAction(MouseEvent event) {
    generateReport("StockReport");
}

@FXML
void productReportOnAction(MouseEvent event) {
    generateReport("ProductReport");
}

@FXML
void customerReportOnAction(MouseEvent event) {
    generateReport("CustomerReport");
}

@FXML
void purchaseReportOnAction(MouseEvent event) {
    generateReport("PurchaseReport");
}

private void generateReport(String reportName) {
    try {
        Connection connection = DBConnection.getInstance().getConnection();

        String outputPath = System.getProperty("user.home")
                + File.separator + reportName + ".pdf";

        JasperReportService.generatePdf(
                connection,
                reportName,
                outputPath
        );

        Desktop.getDesktop().open(new File(outputPath));

        showAlert(reportName + " Generated Successfully!");

    } catch (Exception e) {
        e.printStackTrace();
        showAlert("Report Generation Failed!");
    }
}
    //////////////////////////////////////////////////////////////////////////

    private void showAlert(String msg) {
        new Alert(Alert.AlertType.INFORMATION, msg).show();
    }    
}
