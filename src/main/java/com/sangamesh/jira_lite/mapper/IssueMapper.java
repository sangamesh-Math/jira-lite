package com.sangamesh.jira_lite.mapper;

import com.sangamesh.jira_lite.config.MapStructConfig;
import com.sangamesh.jira_lite.dto.CreateIssueRequest;
import com.sangamesh.jira_lite.dto.IssueResponse;
import com.sangamesh.jira_lite.entity.Issue;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapStructConfig.class)
public interface IssueMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true) // defaulted in entity
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "assignedTo", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Issue toEntity(CreateIssueRequest request);

    @Mapping(target = "createdById", source = "createdBy.id")
    @Mapping(target = "assignedToId", source = "assignedTo.id")
    IssueResponse toResponse(Issue issue);
}
