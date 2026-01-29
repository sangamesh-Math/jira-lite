package com.sangamesh.jira_lite.service;

import com.sangamesh.jira_lite.dto.LoginRequest;
import com.sangamesh.jira_lite.dto.LoginResponse;
import com.sangamesh.jira_lite.dto.RefreshTokenResponse;

public interface AuthServiceIntf {
    public LoginResponse login(LoginRequest request);
    public RefreshTokenResponse refresh(String refreshTokenValue);
    public void logout(Long userId);
}
