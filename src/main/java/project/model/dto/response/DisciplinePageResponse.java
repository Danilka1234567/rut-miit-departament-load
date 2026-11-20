package project.model.dto.response;

import java.util.List;

public record DisciplinePageResponse(
        long total,
        List<DisciplineResponse> items
) {
}
