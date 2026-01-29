package com.sangamesh.jira_lite.dto;

import jakarta.validation.constraints.NotBlank;

public class RefreshTokenRequest {


    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    @NotBlank
    private String refreshToken;

}
