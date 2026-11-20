package project.model.dto.response;

import java.util.List;

public record EmployeesPageResponse(
        long total,
        List<EmployeeResponse> employees
) {
}
