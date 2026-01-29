package com.sangamesh.jira_lite.service;

import com.sangamesh.jira_lite.dto.CreateIssueRequest;
import com.sangamesh.jira_lite.dto.IssueResponse;
import com.sangamesh.jira_lite.dto.UpdateIssueStatusRequest;

public interface IssueServiceIntf {
    public IssueResponse createIssue(CreateIssueRequest request, Long creatorId);
    public IssueResponse assignIssue(Long issueId, Long assigneeId);
    public IssueResponse changeStatus(Long issueId, UpdateIssueStatusRequest request, Long currentUserId);
}
