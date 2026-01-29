package com.sangamesh.jira_lite.service.impl;

import com.sangamesh.jira_lite.dto.AuditLogResponse;
import com.sangamesh.jira_lite.entity.AuditLog;
import com.sangamesh.jira_lite.entity.Issue;
import com.sangamesh.jira_lite.entity.User;
import com.sangamesh.jira_lite.enums.IssueStatus;
import com.sangamesh.jira_lite.mapper.AuditLogMapper;
import com.sangamesh.jira_lite.repository.AuditLogRepository;
import com.sangamesh.jira_lite.service.AuditServiceIntf;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuditServiceImpl implements AuditServiceIntf {

    private final AuditLogRepository auditLogRepository;
    private final AuditLogMapper auditLogMapper;


    public AuditServiceImpl(AuditLogRepository auditLogRepository,
                            AuditLogMapper auditLogMapper) {
        this.auditLogRepository = auditLogRepository;
        this.auditLogMapper = auditLogMapper;
    }


//    @Override
    public void logStatusChange(Issue issue, IssueStatus oldStatus, IssueStatus newStatus, User user) {
        AuditLog log = new AuditLog();
        log.setIssue(issue);
        log.setOldStatus(oldStatus);
        log.setNewStatus(newStatus);
        log.setChangedByUserId(user.getId());
        log.setAuthor(user);
       String content = "User " + user.getUsername()
                + " changed status from "
                + oldStatus + " to " + newStatus;
       log.setContent(content);

        auditLogRepository.save(log);
    }


//    @Override
    public List<AuditLogResponse> getAuditLogsByIssue(Long issueId) {
        List<AuditLog> auditLogResponses = auditLogRepository.findByIssue_IdOrderByCreatedAtAsc(issueId);
        List<AuditLogResponse> auditLogResponses2 =  auditLogResponses.stream()
                .map(auditLogMapper::toResponse)
                .collect(Collectors.toList());
//        auditLogResponses2.forEach(a -> System.out.println("DTO createdAt = " + a.getCreatedAt()));
        return auditLogResponses2;

    }
}
