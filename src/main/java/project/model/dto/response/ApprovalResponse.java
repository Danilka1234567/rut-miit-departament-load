package project.model.dto.response;

import project.model.dto.ApprovalSubject;
import project.model.entities.ApprovalData;

import java.time.Instant;

public record ApprovalResponse(
    Long id,
    String kind,
    String status,
    Instant createdAt,
    ApprovalSubject subject,
    ApprovalData before,
    ApprovalData after
) {}
