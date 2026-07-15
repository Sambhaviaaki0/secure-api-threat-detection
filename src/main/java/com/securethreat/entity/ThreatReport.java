package com.securethreat.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * JPA entity mapped to the {@code threat_reports} table.
 * Represents a user-submitted security threat report.
 */
@Entity
@Table(name = "threat_reports")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ThreatReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(name = "suspicious_url", length = 255)
    private String suspiciousUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Severity severity;

    @Column(name = "reported_at")
    private LocalDateTime reportedAt;

    /** The user who submitted this report. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @PrePersist
    public void prePersist() {
        this.reportedAt = LocalDateTime.now();
    }

    /** Threat severity levels. */
    public enum Severity {
        LOW,
        MEDIUM,
        HIGH
    }
}
