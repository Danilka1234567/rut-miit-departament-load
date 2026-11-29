package project.model.services;

import lombok.NonNull;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.model.dto.response.EmployeeResponse;
import project.model.dto.response.EmployeesPageResponse;
import project.model.entities.ApprovalData;
import project.model.entities.employees.BaseEmployee;
import project.model.entities.employees.Teacher;
import project.model.entities.enums.Position;
import project.model.entities.enums.UserRole;
import project.model.exceptions.IllegalDuplicateException;
import project.model.exceptions.UserNotFoundException;
import project.model.exceptions.ValidationError;
import project.model.repository.EmployeeRepository;
import project.model.vo.Email;
import project.model.vo.PasswordHash;
import project.model.vo.PhoneNumber;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Transactional
    protected void saveEmployee(ApprovalData employeeData){
        String fullName = employeeData.getFullName();
        Email email = employeeData.getEmail();
        PhoneNumber phone = employeeData.getPhone();
        UserRole role = employeeData.getRole();
        PasswordHash passwordHash = employeeData.getPasswordHash();
        Position position = employeeData.getPosition();

        validateUnique(email, phone);

        employeeRepository.save(role.create(
                fullName,
                email,
                passwordHash,
                phone,
                position
        ));
    }

    @Transactional
    protected void updateEmployee(Long id, ApprovalData employeeData){

        BaseEmployee employeeFromDb = getEmployee(id);

        String changedFullName = employeeData.getFullName();
        PasswordHash changedPasswordHash = employeeData.getPasswordHash();
        PhoneNumber changedPhone = employeeData.getPhone();
        Email changedEmail = employeeData.getEmail();
        Position changedPosition = employeeData.getPosition();
        UserRole changedRole = employeeData.getRole();

        if (changedEmail != null && ! changedEmail.equals(employeeFromDb.getEmail()))
            validateUnique(changedEmail);

        if ( changedPhone != null && ! changedPhone.equals(employeeFromDb.getPhoneNumber()))
            validateUnique(changedPhone);


        UserRole currentRole = changedRole != null ? changedRole : employeeFromDb.getRole();

        employeeRepository.save(
                 currentRole.create(
                         id,
                         changedFullName != null ? changedFullName : employeeFromDb.getFullName(),
                         changedEmail != null ? changedEmail : employeeFromDb.getEmail(),
                         changedPasswordHash != null ? changedPasswordHash : employeeFromDb.getPasswordHash(),
                         changedPhone != null ? changedPhone : employeeFromDb.getPhoneNumber(),
                         currentRole == UserRole.TEACHER ?
                                 changedPosition != null ? changedPosition :
                                         ((Teacher) employeeFromDb).getPosition() : null
                 )
        );
    }

    @Transactional
    protected void deleteEmployee(Long id){
        validateEmployeeExistence(id);
        employeeRepository.deleteById(id);
    }

    public void validateUnique(Email email, PhoneNumber phoneNumber){
        validateUnique(email);
        validateUnique(phoneNumber);
    }

    public void validateUnique(Email email){
        if (employeeRepository.existsByEmail(email)){
            throw new IllegalDuplicateException(
                    "Пользователь с такой почтой уже существует в бд",
                    "email",
                    "Введите другуб почту"
            );
        }
    }

    public void validateEmployeeExistence(Long id){
        if (!employeeRepository.existsById(id)){
            throw new UserNotFoundException(
                    "Пользователя с таким айди не существует!",
                    "id",
                    ""
            );
        }
    }

    public void validateUnique(PhoneNumber phoneNumber){
        if (employeeRepository.existsByPhoneNumber(phoneNumber)){
            throw new IllegalDuplicateException(
                    "Пользователь с таким номером телефона уже есть в бд",
                    "phone",
                    "Введите другой номер"
            );
        }
    }

    public EmployeeResponse getEmployeeResponse(Long id){
        return Mapper.mapEmployeeToResponse(getEmployee(id));
    }

    protected BaseEmployee getEmployee(Long id){
        if (id == null)
            throw new ValidationError(
                    "Айди сотрудника не может быть null!",
                    "id",
                    "Введите правильный айди"
            );
        return employeeRepository.findById(id)
                .orElseThrow(
                        () -> new UserNotFoundException(
                                "Пользователь с таким айди не найден!",
                                "id",
                                "Введите другой айди"
                        )
                );
    }

    protected BaseEmployee getEmployee(Email email){
        return employeeRepository.findByEmail(email).orElseThrow(
                () -> new UserNotFoundException(
                        "Пользователь с такой почтой не найден!",
                        "email",
                        "Введите другую почту"
                )
        );
    }

    public EmployeesPageResponse getEmployeesPage(String query, int limit, int offset, UserRole role){
        int safeLimit = Math.max(limit, 1);
        int safeOffset = Math.max(offset, 0);
        int page = safeOffset / safeLimit;
        Pageable pageable = PageRequest.of(page, safeLimit);

        List<EmployeeResponse> items = null;
        if (query != null && role != null){
            items = employeeRepository.findAllByFullNameContainingAndRole(
                    query, pageable, role
            ).map(Mapper::mapEmployeeToResponse).stream().toList();
        }else if (role != null){
            items = employeeRepository.findAllByRole(
                    role, pageable
            ).map(Mapper::mapEmployeeToResponse).stream().toList();
        } else if (query != null) {
            items = employeeRepository.findAllByFullNameContaining(
                    query, pageable
            ).map(Mapper::mapEmployeeToResponse).stream().toList();
        } else {
            items = employeeRepository.findAll(pageable)
                    .map(Mapper::mapEmployeeToResponse).stream().toList();
        }

        return new EmployeesPageResponse(
                employeeRepository.count(),
                items
        );
    }
}