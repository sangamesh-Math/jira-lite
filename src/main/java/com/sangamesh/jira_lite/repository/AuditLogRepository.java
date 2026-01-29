package com.sangamesh.jira_lite.repository;

import com.sangamesh.jira_lite.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
    List<AuditLog> findByIssue_IdOrderByCreatedAtAsc(Long issueId);
}
