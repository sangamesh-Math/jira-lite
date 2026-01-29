package com.sangamesh.jira_lite.entity;

import com.sangamesh.jira_lite.enums.IssueStatus;
import com.sangamesh.jira_lite.enums.IssueType;
import com.sangamesh.jira_lite.enums.Priority;
import com.sangamesh.jira_lite.enums.Severity;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "issues")
public class Issue {

    public Issue() {
    }

    public Issue(User assignedTo, LocalDateTime createdAt, User createdBy, String description, Long id, Priority priority, Severity severity, IssueStatus status, String title, IssueType type) {
        this.assignedTo = assignedTo;
        this.createdAt = createdAt;
        this.createdBy = createdBy;
        this.description = description;
        this.id = id;
        this.priority = priority;
        this.severity = severity;
        this.status = status;
        this.title = title;
        this.type = type;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public IssueType getType() {
        return type;
    }

    public void setType(IssueType type) {
        this.type = type;
    }

    public IssueStatus getStatus() {
        return status;
    }

    public void setStatus(IssueStatus status) {
        this.status = status;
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

    public User getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(User createdBy) {
        this.createdBy = createdBy;
    }

    public User getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(User assignedTo) {
        this.assignedTo = assignedTo;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Column(nullable = false, length = 100)
    private String title;


    @Column(nullable = false, length = 1000)
    private String description;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IssueType type;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IssueStatus status;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Priority priority;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Severity severity;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by", nullable = false)
    private User createdBy;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_to")
    private User assignedTo;


    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;


    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.status = IssueStatus.OPEN;
    }

    public void changeStatus(IssueStatus newStatus) {
        if (this.status == IssueStatus.CLOSED) {
            throw new IllegalStateException("Closed issues cannot be modified");
        }


        if (this.status == IssueStatus.OPEN && newStatus == IssueStatus.CLOSED) {
            throw new IllegalStateException("Issue must be IN_PROGRESS before closing");
        }


        this.status = newStatus;
    }

}
