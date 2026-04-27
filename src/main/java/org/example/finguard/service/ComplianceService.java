package org.example.finguard.service;

import org.example.finguard.model.ComplianceReport;
import org.example.finguard.repository.ComplianceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.FileWriter;
import java.time.LocalDate;
import java.util.List;

@Service
public class ComplianceService {

    @Autowired
    private ComplianceRepository repository;

    // Generate Report
    public ComplianceReport generateReport(int fraudCases, double riskScores) {
        ComplianceReport report = new ComplianceReport(
                fraudCases,
                riskScores,
                LocalDate.now()
        );

        System.out.println("AUDIT: Report Generated at " + LocalDate.now());

        return repository.save(report);
    }

    // Get All Reports
    public List<ComplianceReport> getAllReports() {
        return repository.findAll();
    }

    // Export to CSV
    public String exportReportsToCSV() {
        List<ComplianceReport> reports = repository.findAll();

        try {
            FileWriter writer = new FileWriter("reports.csv");

            writer.append("ReportID,FraudCases,RiskScores,GeneratedDate\n");

            for (ComplianceReport r : reports) {
                writer.append(r.getReportId() + ",")
                        .append(r.getFraudCases() + ",")
                        .append(r.getRiskScores() + ",")
                        .append(r.getGeneratedDate().toString())
                        .append("\n");
            }

            writer.flush();
            writer.close();

            return "CSV Exported Successfully";
        } catch (Exception e) {
            return "Error exporting CSV";
        }
    }
}
