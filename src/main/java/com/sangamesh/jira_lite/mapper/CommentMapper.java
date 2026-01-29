package com.sangamesh.jira_lite.mapper;

import com.sangamesh.jira_lite.config.MapStructConfig;
import com.sangamesh.jira_lite.dto.CommentResponse;
import com.sangamesh.jira_lite.entity.Comment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapStructConfig.class)
public interface CommentMapper {
    @Mapping(target = "authorId", source = "author.id")
    CommentResponse toResponse(Comment comment);
}
