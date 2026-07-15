package com.securethreat.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Response payload representing a threat report.
 * Exposes only safe, client-facing fields.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ThreatReportResponse {

    private Long id;
    private String title;
    private String description;
    private String suspiciousUrl;
    private String severity;
    private LocalDateTime reportedAt;
    private Long userId;
    private String username;
}
