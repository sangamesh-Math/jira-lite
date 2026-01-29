package com.sangamesh.jira_lite.repository;

import com.sangamesh.jira_lite.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByIssue_IdOrderByCreatedAtAsc(Long issueId);
}
