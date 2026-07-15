package com.securethreat.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * Request payload for submitting a new threat report.
 * The reporting user and timestamp are derived server-side.
 */
@Data
public class ThreatReportRequest {

    @NotBlank(message = "Title is required")
    @Size(max = 100, message = "Title must not exceed 100 characters")
    private String title;

    @NotBlank(message = "Description is required")
    @Size(min = 10, max = 2000, message = "Description must be between 10 and 2000 characters")
    private String description;

    /** Optional — the suspicious URL that was observed. */
    private String suspiciousUrl;

    /** Optional — defaults to LOW if not provided. Valid: LOW, MEDIUM, HIGH. */
    private String severity;
}
