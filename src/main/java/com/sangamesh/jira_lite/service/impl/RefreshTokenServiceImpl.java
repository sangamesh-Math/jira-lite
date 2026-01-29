package com.sangamesh.jira_lite.service.impl;

import com.sangamesh.jira_lite.dto.RefreshTokenResponse;
import com.sangamesh.jira_lite.entity.RefreshToken;
import com.sangamesh.jira_lite.entity.User;
import com.sangamesh.jira_lite.exception.InvalidTokenException;
import com.sangamesh.jira_lite.repository.RefreshTokenRepository;
import com.sangamesh.jira_lite.security.JwtTokenProvider;
import com.sangamesh.jira_lite.service.RefreshTokenServiceIntf;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.sql.Ref;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class RefreshTokenServiceImpl implements RefreshTokenServiceIntf {

    private final RefreshTokenRepository refreshTokenRepository;

    @Value("${jwt.refresh-expiration-ms}")
    private long refreshTokenExpirationMs;

    public RefreshTokenServiceImpl(RefreshTokenRepository refreshTokenRepository) {
        this.refreshTokenRepository = refreshTokenRepository;
    }

    public RefreshToken createRefreshToken(User user) {

        refreshTokenRepository.deleteByUser_Id(user.getId());

        refreshTokenRepository.findByUserId(user.getId());


        RefreshToken token = new RefreshToken();
        token.setUser(user);
        token.setToken(UUID.randomUUID().toString());
        token.setExpiryDate(
                Instant.now().plusMillis(refreshTokenExpirationMs)
        );

        return refreshTokenRepository.save(token);
    }

    public RefreshTokenResponse refresh(String refreshTokenValue,
                                        JwtTokenProvider jwtTokenProvider) {

        RefreshToken token = refreshTokenRepository.findByToken(refreshTokenValue)
                .orElseThrow(() -> new InvalidTokenException("Invalid refresh token"));

        if (token.isExpired()) {
            refreshTokenRepository.delete(token);
            throw new InvalidTokenException("Refresh token expired");
        }

        String newAccessToken =
                jwtTokenProvider.generateToken(token.getUser().getUsername());

        RefreshTokenResponse response = new RefreshTokenResponse();
        response.setAccessToken(newAccessToken);
        response.setRefreshToken(token.getToken());
        return response;
    }

    public void deleteByUserId(Long userId) {
        refreshTokenRepository.deleteByUser_Id(userId);
    }
}