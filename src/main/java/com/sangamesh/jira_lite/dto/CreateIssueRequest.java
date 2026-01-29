package com.sangamesh.jira_lite.dto;

import com.sangamesh.jira_lite.enums.IssueType;
import com.sangamesh.jira_lite.enums.Priority;
import com.sangamesh.jira_lite.enums.Severity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateIssueRequest {

    @NotBlank
    private String title;


    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public IssueType getType() {
        return type;
    }

    public void setType(IssueType type) {
        this.type = type;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public Severity getSeverity() {
        return severity;
    }

    public void setSeverity(Severity severity) {
        this.severity = severity;
    }

    @NotBlank
    private String description;


    @NotNull
    private IssueType type;


    @NotNull
    private Priority priority;


    @NotNull
    private Severity severity;


// getters and setters
}
