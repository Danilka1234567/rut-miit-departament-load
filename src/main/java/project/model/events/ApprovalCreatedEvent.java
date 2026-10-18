package project.model.events;


import project.model.dto.PendingEmployeeData;

public record ApprovalCreatedEvent(
        Long approvalId,
        String kind,
        Long employeeId,
        Long disciplineId,
        PendingEmployeeData before,
        PendingEmployeeData after
) {}