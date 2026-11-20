package project.model.dto.response;

import java.util.List;

public record ApprovalsPageResponse(
        int total,
        List<ApprovalResponse> items
) {}
