package com.sangamesh.jira_lite.service.impl;

import com.sangamesh.jira_lite.dto.CreateIssueRequest;
import com.sangamesh.jira_lite.dto.IssueResponse;
import com.sangamesh.jira_lite.dto.UpdateIssueStatusRequest;
import com.sangamesh.jira_lite.entity.Issue;
import com.sangamesh.jira_lite.entity.User;
import com.sangamesh.jira_lite.enums.IssueStatus;
import com.sangamesh.jira_lite.exception.InvalidStatusTransitionException;
import com.sangamesh.jira_lite.exception.ResourceNotFoundException;
import com.sangamesh.jira_lite.mapper.IssueMapper;
import com.sangamesh.jira_lite.repository.IssueRepository;
import com.sangamesh.jira_lite.repository.UserRepository;
import com.sangamesh.jira_lite.service.IssueServiceIntf;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class IssueServiceImpl implements IssueServiceIntf {


    private final IssueRepository issueRepository;
    private final UserRepository userRepository;
    private final IssueMapper issueMapper;
    private final AuditServiceImpl auditService;


    public IssueServiceImpl(IssueRepository issueRepository,
                            UserRepository userRepository,
                            IssueMapper issueMapper,
                            AuditServiceImpl auditService) {
        this.issueRepository = issueRepository;
        this.userRepository = userRepository;
        this.issueMapper = issueMapper;
        this.auditService = auditService;
    }

//    @Override
    public IssueResponse createIssue(CreateIssueRequest request, Long creatorId) {
        User creator = userRepository.findById(creatorId)
                .orElseThrow(() -> new ResourceNotFoundException("Creator not found"));


        Issue issue = issueMapper.toEntity(request);
        issue.setCreatedBy(creator);


        Issue saved = issueRepository.save(issue);
        return issueMapper.toResponse(saved);
    }


//    @Override
    public IssueResponse assignIssue(Long issueId, Long assigneeId) {


        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new ResourceNotFoundException("Issue not found"));


        User assignee = userRepository.findById(assigneeId)
                .orElseThrow(() -> new ResourceNotFoundException("Assignee not found"));


        issue.setAssignedTo(assignee);
        return issueMapper.toResponse(issueRepository.save(issue));
    }

//    @Override
    @Transactional
    public IssueResponse changeStatus(Long issueId,
                                      UpdateIssueStatusRequest request,
                                      Long currentUserId) {
        User user = userRepository.findById(currentUserId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new ResourceNotFoundException("Issue not found"));

        IssueStatus oldStatus = issue.getStatus();


        try {
            issue.changeStatus(request.getStatus());
        } catch (IllegalStateException ex) {
            throw new InvalidStatusTransitionException(ex.getMessage());
        }
    System.out.println(userRepository);




        auditService.logStatusChange(issue, oldStatus, issue.getStatus(), user);


        return issueMapper.toResponse(issue);
    }


//    @Override
    public IssueResponse getIssueById(Long id) {
        Issue issue = issueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Issue not found"));


        return issueMapper.toResponse(issue);
    }
}