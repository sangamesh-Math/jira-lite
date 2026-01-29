package com.sangamesh.jira_lite.repository;

import com.sangamesh.jira_lite.entity.Issue;
import com.sangamesh.jira_lite.enums.IssueStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IssueRepository extends JpaRepository<Issue, Long> {

    List<Issue> findByStatus(IssueStatus status);

    List<Issue> findByAssignedTo_Id(Long userId);
}
