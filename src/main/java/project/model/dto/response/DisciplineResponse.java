package project.model.dto.response;

public record DisciplineResponse(
    Long disciplineId,
    String name,
    int hours,
    boolean assigned
) { }
