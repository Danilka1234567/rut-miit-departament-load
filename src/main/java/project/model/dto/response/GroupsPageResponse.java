package project.model.dto.response;

import java.util.List;

public record GroupsPageResponse(
    int total,
    List<GroupResponse> items
) {}
