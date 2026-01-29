package com.sangamesh.jira_lite.controller;

import com.sangamesh.jira_lite.dto.CreateUserRequest;
import com.sangamesh.jira_lite.dto.UserResponse;
import com.sangamesh.jira_lite.dto.common.ApiResponse;
import com.sangamesh.jira_lite.enums.Role;
import com.sangamesh.jira_lite.service.UserServiceIntf;
import com.sangamesh.jira_lite.service.impl.UserServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {


    private final UserServiceIntf userService;


    public UserController(UserServiceIntf userService) {
        this.userService = userService;
    }


    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ApiResponse<UserResponse> createUser(@RequestBody CreateUserRequest request) {
//        Role currentRole = Role.valueOf(
//                SecurityContextHolder.getContext().getAuthentication()
//                        .getAuthorities().iterator().next().getAuthority()
//                        .replace("ROLE_", "")
//        );
        return ApiResponse.success(userService.createUser(request));

    }


    @GetMapping("/{id}")
    public ApiResponse<UserResponse> getUser(@PathVariable Long id) {

        return ApiResponse.success(userService.getUserById(id));
    }
}
