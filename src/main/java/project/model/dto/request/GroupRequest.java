package project.model.dto.request;

import java.util.List;

public record GroupRequest(
        String name,
        Integer groupNumber,
        List<Long> assignedDisciplinesIds
) {}
