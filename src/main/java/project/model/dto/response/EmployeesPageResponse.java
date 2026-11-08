package project.model.dto.response;

import java.util.List;

public record EmployeesPageResponse(
        List<EmployeeResponse> employees,
        long total
) {
}
