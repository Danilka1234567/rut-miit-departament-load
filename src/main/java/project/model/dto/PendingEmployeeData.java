package project.model.dto;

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
@NoArgsConstructor()
@EqualsAndHashCode
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class PendingEmployeeData {

    private String fullName;
    private String position;
    private String email;
    private String passwordHash;
    private String phone;
    private String role;


    public static PendingEmployeeData fromEmployee(BaseEmployee employee){
       return new PendingEmployeeData(
                employee.getFullName(),
        employee.getRole() == UserRole.TEACHER ? ((Teacher) employee).getPosition().name() : null,
        employee.getEmail().getValue(),
        employee.getPasswordHash().getValue(),
        employee.getPhoneNumber().getValue(),
        employee.getRole().name()
        );
    }

    public BaseEmployee toEmployee(){
        return UserRole.fromString(role).create(
                fullName,
                new Email(email),
                new PasswordHash(passwordHash),
                new PhoneNumber(phone),
                position != null ? Position.fromString(position) : null
        );
    }

}
