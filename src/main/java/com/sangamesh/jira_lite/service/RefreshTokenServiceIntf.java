package com.sangamesh.jira_lite.service;

import com.sangamesh.jira_lite.dto.RefreshTokenResponse;
import com.sangamesh.jira_lite.entity.RefreshToken;
import com.sangamesh.jira_lite.entity.User;
import com.sangamesh.jira_lite.security.JwtTokenProvider;

public interface RefreshTokenServiceIntf {
    public RefreshToken createRefreshToken(User user);
    public RefreshTokenResponse refresh(String refreshTokenValue, JwtTokenProvider jwtTokenProvider);
    public void deleteByUserId(Long userId);
}
