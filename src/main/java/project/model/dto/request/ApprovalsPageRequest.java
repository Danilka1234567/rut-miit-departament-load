package project.model.dto.request;

public record ApprovalsPageRequest(
        String kind,
        int limit,
        int offset
) { }
