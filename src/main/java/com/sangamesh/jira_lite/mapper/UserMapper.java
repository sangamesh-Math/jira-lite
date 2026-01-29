package com.sangamesh.jira_lite.mapper;

import com.sangamesh.jira_lite.config.MapStructConfig;
import com.sangamesh.jira_lite.dto.CreateUserRequest;
import com.sangamesh.jira_lite.dto.UserResponse;
import com.sangamesh.jira_lite.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapStructConfig.class)
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true) // handled in service
    @Mapping(target = "role", ignore = true) // resolved in service
    @Mapping(target = "createdAt", ignore = true)
    User toEntity(CreateUserRequest request);


    @Mapping(target = "role", source = "role")
    UserResponse toResponse(User user);
}
