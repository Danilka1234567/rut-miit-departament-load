package project.model.services;

import project.model.dto.ApprovalSubject;
import project.model.dto.response.ApprovalResponse;
import project.model.dto.response.EmployeeResponse;
import project.model.entities.Approval;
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

    public static ApprovalResponse mapApprovalToResponse(Approval approval){
        return new ApprovalResponse(
                approval.getId(),
                approval.getKind().name(),
                approval.getStatus().name(),
                approval.getCreatedAt(),
                approval.getEmployee() != null ? new ApprovalSubject(
                        approval.getEmployee().getId(),
                        approval.getEmployee().getFullName()
                ) : null,
                approval.getBefore(),
                approval.getAfter()
        );
    }
}
