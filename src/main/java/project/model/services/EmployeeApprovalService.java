package project.model.services;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.model.dto.request.EmployeeRequest;
import project.model.entities.Approval;
import project.model.entities.ApprovalEmployeeData;
import project.model.entities.employees.BaseEmployee;
import project.model.entities.employees.Teacher;
import project.model.entities.enums.Kind;
import project.model.entities.enums.Position;
import project.model.entities.enums.Status;
import project.model.entities.enums.UserRole;
import project.model.vo.Email;
import project.model.vo.Password;
import project.model.vo.PasswordHash;
import project.model.vo.PhoneNumber;

@Service
@RequiredArgsConstructor
public class EmployeeApprovalService {

    private final EmployeeService employeeService;
    private final ApprovalService approvalService;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public void sendEmployeeCreateApproval(EmployeeRequest request){

        UserRole role = UserRole.fromString(request.getRole());
        Position position = role == UserRole.TEACHER ? Position.fromString(request.getPosition()) : null;

        Email email = new Email(request.getEmail());
        PhoneNumber phone = new PhoneNumber(request.getPhone());
        Password password = new Password(request.getPassword());

        employeeService.validateUnique(email, phone);
        approvalService.save(
                new Approval(
                        Kind.USER_CREATE,
                        Status.PENDING,
                        null,
                        null,
                        null,
                        new ApprovalEmployeeData(
                                request.getFullName(),
                                position,
                                email,
                                phone,
                                role,
                                new PasswordHash(
                                        passwordEncoder.encode(password.getValue())
                                )
                        )
                )
        );
    }

    @Transactional
    public void sendUpdateEmployeeApproval(EmployeeRequest request, Long id){

        BaseEmployee employeeFromDb = employeeService.getEmployeeById(id);

        ApprovalEmployeeData before = new ApprovalEmployeeData();
        ApprovalEmployeeData after = new ApprovalEmployeeData();

        if (request.getFullName() != null){
            before.setFullName(employeeFromDb.getFullName());
            after.setFullName(request.getFullName());
        }

        if (request.getEmail() != null){
            before.setEmail(employeeFromDb.getEmail());
            after.setEmail(new Email(request.getEmail()));
        }

        if (request.getPhone() != null){
            before.setPhone(employeeFromDb.getPhoneNumber());
            after.setPhone(new PhoneNumber(request.getPhone()));
        }

        if (request.getPassword() != null){
            Password password = new Password(request.getPassword());
            before.setPasswordHash(employeeFromDb.getPasswordHash());
            after.setPasswordHash(new PasswordHash(
                    passwordEncoder.encode(password.getValue())
                    )
            );
        }

        if (request.getRole() != null){
            before.setRole(employeeFromDb.getRole());
            after.setRole(UserRole.fromString(request.getRole()));
        }

        if (request.getPosition() != null){

            if (employeeFromDb.getRole() == UserRole.TEACHER){
                before.setPosition( ((Teacher) employeeFromDb).getPosition() );
                after.setPosition(Position.fromString(request.getPosition()));
            }

        }

        Approval approval = new Approval(
                Kind.USER_UPDATE,
                Status.PENDING,
                null,
                employeeFromDb,
                before,
                after
        );

        approvalService.save(approval);
    }

    @Transactional
    public void sendDeleteEmployeeApproval(Long employeeId){
        BaseEmployee employee = employeeService.getEmployeeById(employeeId);

        Approval approval = new Approval(
                Kind.USER_DELETE,
                Status.PENDING,
                null,
                employee,
                new ApprovalEmployeeData(
                        employee.getFullName(),
                        null,
                        employee.getEmail(),
                        employee.getPhoneNumber(),
                        employee.getRole(),
                        null
                ),
                null
        );

        approvalService.save(approval);
    }
}
