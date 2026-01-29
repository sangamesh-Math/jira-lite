package com.sangamesh.jira_lite.mapper;

import com.sangamesh.jira_lite.config.MapStructConfig;
import com.sangamesh.jira_lite.dto.AuditLogResponse;
import com.sangamesh.jira_lite.entity.AuditLog;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapStructConfig.class)
public interface AuditLogMapper {
    @Mapping(target = "changedByUserId", source = "changedByUserId")
    AuditLogResponse toResponse(AuditLog auditLog);
}
