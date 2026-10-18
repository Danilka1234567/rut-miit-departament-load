package project.model.dto.response;

import project.model.entities.employees.BaseEmployee;

import java.util.List;

public record EmployeeSearchResponse(
        List<EmployeeResponse> employees,
        long total
) {
}
