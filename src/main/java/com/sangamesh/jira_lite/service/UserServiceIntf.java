package com.sangamesh.jira_lite.service;

import com.sangamesh.jira_lite.dto.CreateUserRequest;
import com.sangamesh.jira_lite.dto.UserResponse;

public interface UserServiceIntf {
    public UserResponse createUser(CreateUserRequest request);
    public UserResponse getUserById(Long id);
}
