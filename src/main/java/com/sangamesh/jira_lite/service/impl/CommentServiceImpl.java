package com.sangamesh.jira_lite.service.impl;

import com.sangamesh.jira_lite.dto.CommentResponse;
import com.sangamesh.jira_lite.dto.CreateCommentRequest;
import com.sangamesh.jira_lite.entity.Comment;
import com.sangamesh.jira_lite.entity.Issue;
import com.sangamesh.jira_lite.entity.User;
import com.sangamesh.jira_lite.enums.IssueStatus;
import com.sangamesh.jira_lite.exception.CommentNotAllowedException;
import com.sangamesh.jira_lite.exception.ResourceNotFoundException;
import com.sangamesh.jira_lite.mapper.CommentMapper;
import com.sangamesh.jira_lite.repository.CommentRepository;
import com.sangamesh.jira_lite.repository.IssueRepository;
import com.sangamesh.jira_lite.repository.UserRepository;
import com.sangamesh.jira_lite.service.CommentServiceIntf;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommentServiceImpl implements CommentServiceIntf {

    private final CommentRepository commentRepository;
    private final IssueRepository issueRepository;
    private final UserRepository userRepository;
    private final CommentMapper commentMapper;


    public CommentServiceImpl(CommentRepository commentRepository,
                              IssueRepository issueRepository,
                              UserRepository userRepository,
                              CommentMapper commentMapper) {
        this.commentRepository = commentRepository;
        this.issueRepository = issueRepository;
        this.userRepository = userRepository;
        this.commentMapper = commentMapper;
    }


//    @Override
    public CommentResponse addComment(Long issueId,
                                      CreateCommentRequest request,
                                      Long userId) {
        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new ResourceNotFoundException("Issue not found"));


        if (issue.getStatus() == IssueStatus.CLOSED) {
            throw new CommentNotAllowedException("Cannot comment on closed issue");
        }


        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));


        Comment comment = new Comment();
        comment.setIssue(issue);
        comment.setAuthor(user);
        comment.setContent(request.getContent());


        return commentMapper.toResponse(commentRepository.save(comment));
    }


//    @Override
    public List<CommentResponse> getCommentsByIssue(Long issueId) {
        return commentRepository.findByIssue_IdOrderByCreatedAtAsc(issueId)
                .stream()
                .map(commentMapper::toResponse)
                .collect(Collectors.toList());
    }
}
