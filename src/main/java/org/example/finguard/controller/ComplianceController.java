package org.example.finguard.controller;

import org.example.finguard.model.ComplianceReport;
import org.example.finguard.service.ComplianceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/compliance")
public class ComplianceController {

    @Autowired
    private ComplianceService service;

    // Generate Report API
    @PostMapping("/generate")
    public ComplianceReport generateReport(
            @RequestParam int fraudCases,
            @RequestParam double riskScores) {

        return service.generateReport(fraudCases, riskScores);
    }

    // Get Reports
    @GetMapping("/all")
    public List<ComplianceReport> getReports() {
        return service.getAllReports();
    }

    // Export Reports
    @GetMapping("/export")
    public String exportReports() {
        return service.exportReportsToCSV();
    }
}
