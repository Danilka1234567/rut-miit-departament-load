package project.model.dto.response;

import java.util.List;

public record ApprovalsPageResponse(
        List<ApprovalResponse> items,
        int total
) {}
