package org.example.finguard.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class ComplianceReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reportId;

    private int fraudCases;
    private double riskScores;

    private LocalDate generatedDate;

    // Constructors
    public ComplianceReport() {}

    public ComplianceReport(int fraudCases, double riskScores, LocalDate generatedDate) {
        this.fraudCases = fraudCases;
        this.riskScores = riskScores;
        this.generatedDate = generatedDate;
    }

    // Getters & Setters
    public Long getReportId() { return reportId; }

    public int getFraudCases() { return fraudCases; }
    public void setFraudCases(int fraudCases) { this.fraudCases = fraudCases; }

    public double getRiskScores() { return riskScores; }
    public void setRiskScores(double riskScores) { this.riskScores = riskScores; }

    public LocalDate getGeneratedDate() { return generatedDate; }
    public void setGeneratedDate(LocalDate generatedDate) { this.generatedDate = generatedDate; }
}