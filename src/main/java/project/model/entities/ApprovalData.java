package project.model.entities;

import lombok.*;
import project.model.entities.enums.Position;
import project.model.entities.enums.UserRole;
import project.model.vo.Email;
import project.model.vo.PasswordHash;
import project.model.vo.PhoneNumber;
import project.model.vo.Semester;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode
public class ApprovalData {

    private String fullName;
    private Position position;
    private Email email;
    private PhoneNumber phone;
    private UserRole role;
    private PasswordHash passwordHash;

    private String name;
    private int lecture;
    private int practice;
    private int lab;
    private boolean assigned;
    private Semester semester;

    private List<AvailableDisciplineData> availableDisciplineDataList;

    public static ApprovalData employeeData(String fullName, Position position,
                                            Email email, PhoneNumber phone, UserRole role,
                                            PasswordHash passwordHash){
        ApprovalData employeeData = new ApprovalData();
        employeeData.setFullName(fullName);
        employeeData.setPosition(position);
        employeeData.setEmail(email);
        employeeData.setPhone(phone);
        employeeData.setRole(role);
        employeeData.setPasswordHash(passwordHash);
        return employeeData;
    }

    public static ApprovalData disciplineData(String name, int lectureHours, int practiceHours,
                                              int labHours, boolean assigned, Semester semester){
        ApprovalData disciplineData = new ApprovalData();
        disciplineData.setName(name);
        disciplineData.setLecture(lectureHours);
        disciplineData.setPractice(practiceHours);
        disciplineData.setLab(labHours);
        disciplineData.setAssigned(assigned);
        disciplineData.setSemester(semester);
        return disciplineData;
    }

    public static ApprovalData availableDisciplineChangeData(List<AvailableDisciplineData> availableDisciplineDataList){
        ApprovalData data = new ApprovalData();
        data.setAvailableDisciplineDataList(availableDisciplineDataList);
        return data;
    }
}
