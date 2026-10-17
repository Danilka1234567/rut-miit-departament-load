package project.model.services;

import project.model.dto.response.EmployeeResponse;
import project.model.entities.BaseEmployee;

public class Mapper {

    public static EmployeeResponse mapEmployeeToResponse(BaseEmployee employee){
        return new EmployeeResponse(
                employee.getId(),
                employee.getFullName(),
                employee.getPosition(),
                employee.getEmail().getValue(),
                employee.getPhoneNumber().getValue(),
                employee.getRole().name(),
                employee.getStatus().name()
        );
    }

}
