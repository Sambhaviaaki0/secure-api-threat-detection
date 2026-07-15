package com.securethreat.service;

import com.securethreat.dto.ThreatReportRequest;
import com.securethreat.dto.ThreatReportResponse;
import com.securethreat.entity.ThreatReport;
import com.securethreat.entity.User;
import com.securethreat.exception.BadRequestException;
import com.securethreat.exception.ResourceNotFoundException;
import com.securethreat.repository.ThreatReportRepository;
import com.securethreat.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service layer for threat report CRUD operations.
 * Manages report creation, retrieval, and deletion.
 */
@Service
@RequiredArgsConstructor
public class ThreatReportService {

    private final ThreatReportRepository threatReportRepository;
    private final UserRepository userRepository;

    /**
     * Creates a new threat report associated with the authenticated user.
     *
     * @param request  report details
     * @param username authenticated user's username
     * @return the persisted report as a DTO
     */
    public ThreatReportResponse createReport(ThreatReportRequest request, String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));

        ThreatReport.Severity severity = ThreatReport.Severity.LOW;
        if (request.getSeverity() != null) {
            try {
                severity = ThreatReport.Severity.valueOf(request.getSeverity().toUpperCase());
            } catch (IllegalArgumentException e) {
                throw new BadRequestException("Invalid severity. Use: LOW, MEDIUM, or HIGH");
            }
        }

        ThreatReport report = ThreatReport.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .suspiciousUrl(request.getSuspiciousUrl())
                .severity(severity)
                .user(user)
                .build();

        ThreatReport savedReport = threatReportRepository.save(report);

        return convertToResponse(savedReport);
    }

    /**
     * Returns all reports submitted by the specified user.
     *
     * @param username authenticated user's username
     * @return list of the user's threat reports
     */
    public List<ThreatReportResponse> getMyReports(String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));

        List<ThreatReport> reports = threatReportRepository.findByUserId(user.getId());

        return reports.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Returns all threat reports in the system. Intended for admin use.
     */
    public List<ThreatReportResponse> getAllReports() {
        return threatReportRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Deletes a threat report by ID.
     *
     * @param reportId the report to delete
     * @throws ResourceNotFoundException if the report does not exist
     */
    public void deleteReport(Long reportId) {

        if (!threatReportRepository.existsById(reportId)) {
            throw new ResourceNotFoundException("Threat report not found with id: " + reportId);
        }

        threatReportRepository.deleteById(reportId);
    }

    /** Maps a {@link ThreatReport} entity to its API response DTO. */
    private ThreatReportResponse convertToResponse(ThreatReport report) {
        return ThreatReportResponse.builder()
                .id(report.getId())
                .title(report.getTitle())
                .description(report.getDescription())
                .suspiciousUrl(report.getSuspiciousUrl())
                .severity(report.getSeverity().name())
                .reportedAt(report.getReportedAt())
                .userId(report.getUser().getId())
                .username(report.getUser().getUsername())
                .build();
    }
}
