package project.model.services;

import project.model.dto.ApprovalSubject;
import project.model.dto.request.DisciplineRequest;
import project.model.dto.response.ApprovalResponse;
import project.model.dto.response.EmployeeResponse;
import project.model.entities.Approval;
import project.model.entities.ApprovalData;
import project.model.entities.Discipline;
import project.model.entities.employees.BaseEmployee;
import project.model.entities.employees.Teacher;
import project.model.exceptions.UserNotFoundException;
import project.model.vo.Semester;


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

    public static Teacher castEmployeeToTeacher(BaseEmployee employee){
        if (!(employee instanceof Teacher teacher)) {
            throw new UserNotFoundException(
                    "Пользователь не является преподавателем!",
                    "role",
                    "Доступ запрещен"
            );
        }
        return teacher;
    }

    public static Discipline mapRequestToDiscipline(DisciplineRequest request){
        return new Discipline(
                request.getName(),
                new Semester(request.getSemester()),
                request.getHours().lecture(),
                request.getHours().practice(),
                request.getHours().lab()
        );
    }


    public static Discipline mapApprovalAfterToDiscipline(ApprovalData after){
        return new Discipline(
                after.getName(),
                after.getSemester(),
                after.getLecture(),
                after.getPractice(),
                after.getLab()
        );
    }

}
