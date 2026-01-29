package com.sangamesh.jira_lite.controller;

import com.sangamesh.jira_lite.config.SecurityConfig;
import com.sangamesh.jira_lite.dto.CreateIssueRequest;
import com.sangamesh.jira_lite.dto.IssueResponse;
import com.sangamesh.jira_lite.dto.UpdateIssueStatusRequest;
import com.sangamesh.jira_lite.dto.common.ApiResponse;
import com.sangamesh.jira_lite.enums.Role;
import com.sangamesh.jira_lite.security.SecurityUtil;
import com.sangamesh.jira_lite.service.IssueServiceIntf;
import com.sangamesh.jira_lite.service.impl.IssueServiceImpl;
import org.springframework.boot.actuate.endpoint.SecurityContext;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/issues")
public class IssueController {


    private final IssueServiceIntf issueService;


    public IssueController(IssueServiceIntf issueService) {
        this.issueService = issueService;
    }


    @PostMapping("/{userid}")
    public ApiResponse<IssueResponse> createIssue(@RequestBody CreateIssueRequest request, @PathVariable Long userid) {
        return ApiResponse.success(issueService.createIssue(request, userid));
    }


    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{id}/assign/{assigneeId}")
    public ApiResponse<IssueResponse> assignIssue(@PathVariable Long id, @PathVariable Long assigneeId) {
        return ApiResponse.success(issueService.assignIssue(id, assigneeId));
    }


    @PatchMapping("/changestatus/{id}")
    public ApiResponse<IssueResponse> changeStatus(@PathVariable Long id,
                                                  @RequestBody UpdateIssueStatusRequest request) {
        Long currentUserId = SecurityUtil.getCurrentUserId();
        return ApiResponse.success(issueService.changeStatus(id, request, currentUserId));
    }
}
