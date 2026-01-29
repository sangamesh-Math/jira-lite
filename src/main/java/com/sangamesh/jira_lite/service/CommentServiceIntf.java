package com.sangamesh.jira_lite.service;

import com.sangamesh.jira_lite.dto.CommentResponse;
import com.sangamesh.jira_lite.dto.CreateCommentRequest;
import com.sangamesh.jira_lite.dto.IssueResponse;

import java.util.List;

public interface CommentServiceIntf {
    public CommentResponse addComment(Long issueId, CreateCommentRequest request, Long userId);
    public List<CommentResponse> getCommentsByIssue(Long issueId);
}
