package project.model.dto.response;

import java.util.List;

public record TeacherWorkloadResponse(
    TeacherResponse teacher,
    Load load,
    List<DisciplineResponse> items
) { }
