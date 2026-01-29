package com.sangamesh.jira_lite.entity;

import com.sangamesh.jira_lite.enums.IssueStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
public class AuditLog {

    public AuditLog(User author, Long changedByUserId, String content, LocalDateTime createdAt, Long id, Issue issue, IssueStatus newStatus, IssueStatus oldStatus) {
        this.author = author;
        this.changedByUserId = changedByUserId;
        this.content = content;
        this.createdAt = createdAt;
        this.id = id;
        this.issue = issue;
        this.newStatus = newStatus;
        this.oldStatus = oldStatus;
    }

    public AuditLog() {
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "issue_id", nullable = false)
    private Issue issue;

    IssueStatus oldStatus;

    private Long changedByUserId;

    public void setChangedByUserId(Long id) {
        this.changedByUserId = id;
    }

    public Long getChangedByUserId() {
        return changedByUserId;
    }
    public IssueStatus getNewStatus() {
        return newStatus;
    }

    public void setNewStatus(IssueStatus newStatus) {
        this.newStatus = newStatus;
    }

    public IssueStatus getOldStatus() {
        return oldStatus;
    }

    public void setOldStatus(IssueStatus oldStatus) {
        this.oldStatus = oldStatus;
    }

    IssueStatus newStatus;




    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    private User author;


    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Issue getIssue() {
        return issue;
    }

    public void setIssue(Issue issue) {
        this.issue = issue;
    }

    public User getAuthor() {
        return author;
    }

    public void setAuthor(User author) {
        this.author = author;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Column(length = 1000)
    private String content;


    @Column(updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
