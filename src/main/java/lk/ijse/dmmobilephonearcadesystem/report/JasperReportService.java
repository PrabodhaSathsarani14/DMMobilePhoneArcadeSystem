
package lk.ijse.dmmobilephonearcadesystem.report;

import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;


public class JasperReportService {

    public static void generatePdf(Connection connection, String reportFile, String outputPath) throws Exception {
        String resource = "/reports/" + reportFile + ".jrxml";

        try (InputStream input = JasperReportService.class.getResourceAsStream(resource)) {
            if (input == null) {
                throw new IllegalArgumentException("Report file not found: " + resource);
            }

            JasperReport report = JasperCompileManager.compileReport(input);
            Map<String, Object> parameters = new HashMap<>();
            parameters.put("REPORT_TITLE", reportFile);

            JasperPrint jasperPrint = JasperFillManager.fillReport(report, parameters, connection);
            JasperExportManager.exportReportToPdfFile(jasperPrint, outputPath);
        }
    }
}
