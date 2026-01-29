package com.sangamesh.jira_lite.controller;

import com.sangamesh.jira_lite.dto.LoginRequest;
import com.sangamesh.jira_lite.dto.LoginResponse;
import com.sangamesh.jira_lite.dto.RefreshTokenRequest;
import com.sangamesh.jira_lite.dto.RefreshTokenResponse;
import com.sangamesh.jira_lite.dto.common.ApiResponse;
import com.sangamesh.jira_lite.security.SecurityUtil;
import com.sangamesh.jira_lite.service.AuthServiceIntf;
import com.sangamesh.jira_lite.service.impl.AuthServiceImpl;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthServiceIntf authService;

    public AuthController(AuthServiceIntf authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@RequestBody LoginRequest request) {
        System.out.println("CONTROLLER: before service");
        LoginResponse loginResponse = authService.login(request);
        System.out.println("CONTROLLER: after service");
        return ApiResponse.success(loginResponse, "Login successful");
    }

    // 🔹 NEW: refresh token endpoint
    @PostMapping("/refresh")
    public ApiResponse<RefreshTokenResponse> refresh(
            @RequestBody @Valid RefreshTokenRequest request) {

        return ApiResponse.success(authService.refresh(request.getRefreshToken()));
    }

    // 🔹 OPTIONAL but correct
    @PostMapping("/logout")
    public ApiResponse<Void> logout() {
        authService.logout(SecurityUtil.getCurrentUserId());
        return ApiResponse.success(null, "Logged out successfully");
    }
}
