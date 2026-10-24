package project.model.dto.response;

import project.model.dto.ApprovalSubject;
import project.model.entities.ApprovalEmployeeData;

import java.time.Instant;

public record ApprovalResponse(
    Long id,
    String kind,
    String status,
    Instant createdAt,
    ApprovalSubject subject,
    ApprovalEmployeeData before,
    ApprovalEmployeeData after
) {}
