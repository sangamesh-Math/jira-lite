package com.sangamesh.jira_lite.controller;

import com.sangamesh.jira_lite.dto.CommentResponse;
import com.sangamesh.jira_lite.dto.CreateCommentRequest;
import com.sangamesh.jira_lite.dto.common.ApiResponse;
import com.sangamesh.jira_lite.service.CommentServiceIntf;
import com.sangamesh.jira_lite.service.impl.CommentServiceImpl;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("/api/issues/{issueId}/comments")
public class CommentController {

    private final CommentServiceIntf commentService;


    public CommentController(CommentServiceIntf commentService) {
        this.commentService = commentService;
    }


    @PostMapping("/{userId}")
    public ApiResponse<CommentResponse> addComment(@PathVariable Long issueId,
                                                   @RequestBody CreateCommentRequest request, @PathVariable Long userId) {
        return ApiResponse.success(commentService.addComment(issueId, request, userId));
    }

    @GetMapping
    public ApiResponse<List<CommentResponse>> getComments(@PathVariable Long issueId) {
        return ApiResponse.success(commentService.getCommentsByIssue(issueId));
    }
}
