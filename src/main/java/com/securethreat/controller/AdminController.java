package com.securethreat.controller;

import com.securethreat.dto.ThreatReportResponse;
import com.securethreat.service.ThreatReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Admin-only REST controller for platform-wide threat report management.
 * Access is restricted to {@code ROLE_ADMIN} via security configuration.
 */
@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final ThreatReportService threatReportService;

    /**
     * Returns all threat reports across all users.
     */
    @GetMapping("/reports")
    public ResponseEntity<List<ThreatReportResponse>> getAllReports() {
        List<ThreatReportResponse> reports = threatReportService.getAllReports();
        return ResponseEntity.ok(reports);
    }

    /**
     * Deletes a threat report by its ID.
     *
     * @param id report identifier
     * @return confirmation message
     */
    @DeleteMapping("/reports/{id}")
    public ResponseEntity<Map<String, String>> deleteReport(@PathVariable Long id) {
        threatReportService.deleteReport(id);
        return ResponseEntity.ok(Map.of("message", "Report with id " + id + " deleted successfully"));
    }
}
