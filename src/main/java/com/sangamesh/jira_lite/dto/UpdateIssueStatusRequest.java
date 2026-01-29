package com.sangamesh.jira_lite.dto;

import com.sangamesh.jira_lite.enums.IssueStatus;
import jakarta.validation.constraints.NotNull;

public class UpdateIssueStatusRequest {


    public IssueStatus getStatus() {
        return status;
    }

    public void setStatus(IssueStatus status) {
        this.status = status;
    }

    @NotNull
    private IssueStatus status;


}
