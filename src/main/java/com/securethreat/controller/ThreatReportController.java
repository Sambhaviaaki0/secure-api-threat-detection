package com.securethreat.controller;

import com.securethreat.dto.ThreatReportRequest;
import com.securethreat.dto.ThreatReportResponse;
import com.securethreat.service.ThreatReportService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for authenticated users to manage their threat reports.
 * Endpoints are scoped to the currently authenticated user.
 */
@RestController
@RequestMapping("/reports")
@RequiredArgsConstructor
public class ThreatReportController {

    private final ThreatReportService threatReportService;

    /**
     * Returns all threat reports belonging to the authenticated user.
     */
    @GetMapping
    public ResponseEntity<List<ThreatReportResponse>> getMyReports(
            @AuthenticationPrincipal UserDetails userDetails) {

        String username = userDetails.getUsername();
        List<ThreatReportResponse> reports = threatReportService.getMyReports(username);
        return ResponseEntity.ok(reports);
    }

    /**
     * Submits a new threat report on behalf of the authenticated user.
     *
     * @param request     validated report payload
     * @param userDetails injected principal from the security context
     * @return the created report with HTTP 201
     */
    @PostMapping
    public ResponseEntity<ThreatReportResponse> createReport(
            @Valid @RequestBody ThreatReportRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {

        String username = userDetails.getUsername();
        ThreatReportResponse response = threatReportService.createReport(request, username);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
