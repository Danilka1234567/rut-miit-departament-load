package project.model.services;

import project.model.dto.ApprovalSubject;
import project.model.dto.request.DisciplineRequest;
import project.model.dto.request.EmployeeRequest;
import project.model.dto.request.GroupRequest;
import project.model.dto.response.ApprovalResponse;
import project.model.dto.response.DisciplineResponse;
import project.model.dto.response.EmployeeResponse;
import project.model.dto.response.GroupResponse;
import project.model.entities.*;
import project.model.entities.employees.BaseEmployee;
import project.model.entities.employees.Teacher;
import project.model.entities.enums.Kind;
import project.model.entities.enums.Status;
import project.model.entities.enums.UserRole;
import project.model.exceptions.UserNotFoundException;
import project.model.vo.Email;
import project.model.vo.Semester;

import java.util.List;
import java.util.Set;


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

    public static Approval mapDisciplineToApproval(DisciplineRequest request){
        return new Approval(
                Kind.DISCIPLINE_CREATE,
                Status.PENDING,
                null,
                null,
                null,
                ApprovalData.disciplineData(
                        request.getName(),
                        request.getHours().lecture(),
                        request.getHours().practice(),
                        request.getHours().lab(),
                        false,
                        new Semester(request.getSemester())
                )
        );
    }

    public static Approval mapDisciplineToApproval(DisciplineRequest after, Discipline before){
        return new Approval(
                Kind.DISCIPLINE_UPDATE,
                Status.PENDING,
                before,
                null,
                ApprovalData.disciplineData(
                        before.getName(),
                        before.getLectureHours(),
                        before.getPracticeHours(),
                        before.getLabHours(),
                        before.getTeacher() != null,
                        before.getSemester()
                ),
                ApprovalData.disciplineData(
                        after.getName(),
                        after.getHours().lecture(),
                        after.getHours().practice(),
                        after.getHours().lab(),
                        before.getTeacher() != null,
                        before.getSemester()
                )
        );
    }

    public static Approval mapDisciplineToApproval(Discipline before){
        return new Approval(
                Kind.DISCIPLINE_DELETE,
                Status.PENDING,
                before,
                null,
                ApprovalData.disciplineData(
                        before.getName(),
                        before.getLectureHours(),
                        before.getPracticeHours(),
                        before.getLabHours(),
                        before.getTeacher() != null,
                        before.getSemester()
                ),
                null
        );
    }

    public static DisciplineResponse mapDisciplineToResponse(Discipline discipline){
        return new DisciplineResponse(
                discipline.getId(),
                discipline.getName(),
                discipline.getTotalHours(),
                discipline.getTeacher() != null
        );
    }

    public static Group mapRequestToGroup(GroupRequest request, Set<Discipline> assignedDisciplines){
        return new Group(
                request.name(),
                request.groupNumber() / 100,
                request.groupNumber() % 10,
                request.groupNumber() / 10 % 10 == 7,
                assignedDisciplines
        );
    }

    public static Group mapRequestToGroup(GroupRequest request, Long id, Set<Discipline> assignedDisciplines){
        Group group = mapRequestToGroup(request, assignedDisciplines);
        group.setId(id);
        return group;
    }

    public static GroupResponse mapGroupToResponse(Group group){
        return new GroupResponse(
                group.getName(),
                group.getCourse() * 100 + (group.isDistanceLearning() ? 7 : 1) * 10 + group.getGroupNumber(),
                group.getDisciplines().stream().map(
                        Mapper::mapDisciplineToResponse
                ).toList()
        );
    }

    public static AvailableDisciplineData mapDisciplineToData(Discipline disciplineWithId){
        return new AvailableDisciplineData(
                disciplineWithId.getId(),
                disciplineWithId.getName(),
                disciplineWithId.getSemester()
        );
    }
}
