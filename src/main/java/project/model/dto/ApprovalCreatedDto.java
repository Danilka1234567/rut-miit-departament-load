package project.model.dto;

import project.model.services.EventPushService;

public record ApprovalCreatedDto(
        Long id,
        String kind,
        EventPushService.ApprovalPushDto data
) {
}
