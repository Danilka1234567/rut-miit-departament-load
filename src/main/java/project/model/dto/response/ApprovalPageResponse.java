package project.model.dto.response;

import java.util.List;

public record ApprovalPageResponse(
        List<ApprovalResponse> items,
        int total
) {}
