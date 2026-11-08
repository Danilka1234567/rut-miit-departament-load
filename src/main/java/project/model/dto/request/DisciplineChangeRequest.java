package project.model.dto.request;

public record DisciplineChangeRequest(
    String action,
    Long disciplineId,
    DisciplineRequest data
) { }
