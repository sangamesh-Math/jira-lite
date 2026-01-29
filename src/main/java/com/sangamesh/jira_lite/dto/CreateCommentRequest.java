package com.sangamesh.jira_lite.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateCommentRequest {

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @NotBlank
    private String content;

}
