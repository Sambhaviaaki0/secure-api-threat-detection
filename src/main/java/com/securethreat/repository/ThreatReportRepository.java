package com.securethreat.repository;

import com.securethreat.entity.ThreatReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/** Spring Data repository for {@link ThreatReport} entities. */
@Repository
public interface ThreatReportRepository extends JpaRepository<ThreatReport, Long> {

    /** Returns all threat reports submitted by the given user. */
    List<ThreatReport> findByUserId(Long userId);

    /** Returns the number of reports submitted by the given user. */
    long countByUserId(Long userId);
}
