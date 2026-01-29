package com.sangamesh.jira_lite.service;

import com.sangamesh.jira_lite.dto.AuditLogResponse;
import com.sangamesh.jira_lite.entity.Issue;
import com.sangamesh.jira_lite.entity.User;
import com.sangamesh.jira_lite.enums.IssueStatus;

import java.util.List;

public interface AuditServiceIntf {
    public void logStatusChange(Issue issue, IssueStatus oldStatus, IssueStatus newStatus, User user);
    public List<AuditLogResponse> getAuditLogsByIssue(Long issueId);
}
