package com.sangamesh.jira_lite.controller;

import com.sangamesh.jira_lite.dto.AuditLogResponse;
import com.sangamesh.jira_lite.dto.common.ApiResponse;
import com.sangamesh.jira_lite.service.AuditServiceIntf;
import com.sangamesh.jira_lite.service.impl.AuditServiceImpl;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/issues/{issueId}/audits")
public class AuditController {


    private final AuditServiceIntf auditService;


    public AuditController(AuditServiceIntf auditService) {
        this.auditService = auditService;
    }


    @GetMapping
    public ApiResponse<List<AuditLogResponse>> getAuditLogs(@PathVariable Long issueId) {
        return ApiResponse.success(auditService.getAuditLogsByIssue(issueId));
    }
}
