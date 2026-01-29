package com.sangamesh.jira_lite.service.impl;

import com.sangamesh.jira_lite.dto.LoginRequest;
import com.sangamesh.jira_lite.dto.LoginResponse;
import com.sangamesh.jira_lite.dto.RefreshTokenResponse;
import com.sangamesh.jira_lite.entity.RefreshToken;
import com.sangamesh.jira_lite.entity.User;
import com.sangamesh.jira_lite.exception.InvalidCredentialsException;
import com.sangamesh.jira_lite.repository.UserRepository;
import com.sangamesh.jira_lite.security.JwtTokenProvider;
import com.sangamesh.jira_lite.service.AuthServiceIntf;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class AuthServiceImpl implements AuthServiceIntf {

    private final UserRepository userRepository;
    private final JwtTokenProvider jwtTokenProvider;
    private final PasswordEncoder passwordEncoder;
    private final RefreshTokenServiceImpl refreshTokenService;

    public AuthServiceImpl(UserRepository userRepository,
                           JwtTokenProvider jwtTokenProvider,
                           PasswordEncoder passwordEncoder,
                           RefreshTokenServiceImpl refreshTokenService) {
        this.userRepository = userRepository;
        this.jwtTokenProvider = jwtTokenProvider;
        this.passwordEncoder = passwordEncoder;
        this.refreshTokenService = refreshTokenService;
    }
    public LoginResponse login(LoginRequest request) {
        System.out.print("SERVICE: entered");
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() ->
                        new InvalidCredentialsException("Invalid username or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("Invalid username or password");
        }

        String accessToken = jwtTokenProvider.generateToken(user.getUsername());

        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user);

        LoginResponse response = new LoginResponse();
        response.setAccessToken(accessToken);
        response.setRefreshToken(refreshToken.getToken());
        return response;
    }

    public RefreshTokenResponse refresh(String refreshTokenValue) {
        return refreshTokenService.refresh(refreshTokenValue, jwtTokenProvider);
    }

    public void logout(Long userId) {
        refreshTokenService.deleteByUserId(userId);
    }
}
