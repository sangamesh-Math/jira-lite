package com.sangamesh.jira_lite.service.impl;

import com.sangamesh.jira_lite.dto.CreateUserRequest;
import com.sangamesh.jira_lite.dto.UserResponse;
import com.sangamesh.jira_lite.entity.User;
import com.sangamesh.jira_lite.enums.Role;
import com.sangamesh.jira_lite.exception.ResourceNotFoundException;
import com.sangamesh.jira_lite.mapper.UserMapper;
import com.sangamesh.jira_lite.repository.UserRepository;
import com.sangamesh.jira_lite.service.UserServiceIntf;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserServiceIntf {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;


    public UserServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           UserMapper userMapper) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.userMapper = userMapper;
    }


//    @Override
    public UserResponse createUser(CreateUserRequest request) {
//        if (currentUserRole != Role.ADMIN) {
//            throw new UnauthorizedActionException("Only ADMIN can create users");
//        }


        User user = userMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.valueOf(request.getRole()));


        User saved = userRepository.save(user);
        return userMapper.toResponse(saved);
    }


//    @Override
    public UserResponse getUserById(Long id) {
        System.out.println(userRepository);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));


        return userMapper.toResponse(user);
    }
}