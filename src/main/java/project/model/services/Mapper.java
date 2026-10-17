package project.model.services;

import project.model.dto.response.EmployeeResponse;
import project.model.entities.employees.BaseEmployee;
import project.model.entities.employees.Teacher;

public class Mapper {

    public static EmployeeResponse mapEmployeeToResponse(BaseEmployee employee){
        return new EmployeeResponse(
                employee.getId(),
                employee.getFullName(),
                employee instanceof Teacher ? ((Teacher) employee).getPosition().name() : null ,
                employee.getEmail().getValue(),
                employee.getPhoneNumber().getValue(),
                employee.getRole().name(),
                employee.getStatus().name()
        );
    }

}
