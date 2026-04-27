package org.example.finguard.repository;

import org.example.finguard.model.ComplianceReport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ComplianceRepository extends JpaRepository<ComplianceReport, Long> {
}
