package project.model.dto.response;

import java.util.List;

public record GroupResponse(
    String name,
    int groupNumber,
    List<DisciplineResponse> assignedDisciplines
){}
