package project.model.entities;

import lombok.*;
import project.model.entities.employees.BaseEmployee;
import project.model.entities.employees.Teacher;
import project.model.entities.enums.Position;
import project.model.entities.enums.UserRole;
import project.model.vo.Email;
import project.model.vo.PasswordHash;
import project.model.vo.PhoneNumber;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class ApprovalEmployeeData {

    private String fullName;
    private Position position;
    private Email email;
    private PhoneNumber phone;
    private UserRole role;
    private PasswordHash passwordHash;

    public static ApprovalEmployeeData fromEmployee(BaseEmployee employee){
        return new ApprovalEmployeeData(
                employee.getFullName(),
                employee.getRole() == UserRole.TEACHER ? ((Teacher) employee).getPosition() : null,
                employee.getEmail(),
                employee.getPhoneNumber(),
                employee.getRole(),
                employee.getPasswordHash()
        );
    }

}
