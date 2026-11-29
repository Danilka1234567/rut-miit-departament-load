package project.model.dto.response;

import java.util.List;

public record GroupResponse(
    Long id,
    String name,
    int groupNumber,
    List<DisciplineResponse> assignedDisciplines
){}
