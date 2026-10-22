package project.model.services;

import lombok.NonNull;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.model.dto.EmployeeData;
import project.model.dto.response.EmployeeResponse;
import project.model.dto.request.EmployeeRequest;
import project.model.entities.employees.BaseEmployee;
import project.model.entities.employees.Teacher;
import project.model.entities.enums.Position;
import project.model.entities.enums.Status;
import project.model.entities.enums.UserRole;
import project.model.exceptions.HasPendingRequestException;
import project.model.exceptions.IllegalDuplicateException;
import project.model.exceptions.UserNotFoundException;
import project.model.repository.ApprovalRepository;
import project.model.repository.EmployeeRepository;
import project.model.vo.Email;
import project.model.vo.Password;
import project.model.vo.PasswordHash;
import project.model.vo.PhoneNumber;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;
    private final ApprovalService approvalService;
    private final ApprovalRepository approvalRepository;

    @Transactional
    public void register(EmployeeRequest request){

        UserRole role = UserRole.fromString(request.getRole());

        Position position = role == UserRole.TEACHER ? Position.fromString(request.getPosition()) : null;

        Email email = new Email(request.getEmail());
        PhoneNumber phone = new PhoneNumber(request.getPhone());
        Password password = new Password(request.getPassword());

        if (employeeRepository.existsByEmail(email)){
            throw new IllegalDuplicateException(
                    "Пользователь с таким email уже существует!",
                    "email",
                    "Введите другой email для регистрации"
            );
        }

        if (employeeRepository.existsByPhoneNumber(phone)){
            throw new IllegalDuplicateException(
                    "Пользователь с таким номером телефоном уже существует!",
                    "phone",
                    "Введите другой номер телефона для регистрации"
            );
        }

        PasswordHash passwordHash = new PasswordHash(passwordEncoder.encode(password.getValue()));
        BaseEmployee employee = role.create(request.getFullName(),email, passwordHash,
                phone, position);

        approvalService.sendUserCreateRequest(EmployeeData.fromEmployee(employee));
    }

    public EmployeeResponse getEmployeeById(@NonNull Long id){
        BaseEmployee employee = employeeRepository.findById(id)
                .orElseThrow(
                        () -> new UserNotFoundException(
                                "Пользователь с таким айди не найден!",
                                "id",
                                "Введите другой айди"
                        )
                );
        return Mapper.mapEmployeeToResponse(employee);
    }

    public Page<EmployeeResponse> getEmployeesPage(int limit, int offset, Status status){
        int safeLimit = Math.max(limit, 1);
        int safeOffset = Math.max(offset, 0);
        int page = safeLimit / safeOffset;
        Pageable pageable = PageRequest.of(page, safeLimit);
        return employeeRepository.findAllByStatus(pageable, status).map(Mapper::mapEmployeeToResponse);
    }


    public void updateEmployeeInfo(EmployeeRequest request, Long id){

        if (approvalRepository.existsByEmployeeIdAndStatus(id, Status.PENDING)){
            throw new HasPendingRequestException(
                    "Заявка на обновление этого пользователя уже создана",
                    "id",
                    "Введите другой айди"
            );
        }

        BaseEmployee employeeFromDb = employeeRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException(
                        "Пользователь с таким айди не найден",
                        "id",
                        "Введите другой айди"
                )
        );

        EmployeeData before = new EmployeeData();
        EmployeeData after = new EmployeeData();
        if (request.getFullName() != null){
            before.setFullName(employeeFromDb.getFullName());
            employeeFromDb.setFullName(request.getFullName());
            after.setEmail(employeeFromDb.getFullName());
        }

        if (request.getPhone() != null){
            if (employeeRepository.existsByPhoneNumber(new PhoneNumber(request.getPhone()))){
                throw new IllegalDuplicateException(
                        "Пользователь с таким номером телефона уже есть в бд",
                        "phone",
                        "Введите другой номер"
                );
            }

            before.setPhone(employeeFromDb.getPhoneNumber().getValue());
            employeeFromDb.setPhoneNumber(new PhoneNumber(request.getPhone()));
            after.setPhone(employeeFromDb.getPhoneNumber().getValue());
        }

        if (request.getEmail() != null){
            if (employeeRepository.existsByEmail(new Email(request.getEmail()))){
                throw new IllegalDuplicateException(
                        "Пользователь с такой почтой уже существует в бд",
                        "email",
                        "Введите другуб почту"
                );
            }
            before.setEmail(employeeFromDb.getEmail().getValue());
            employeeFromDb.setEmail(new Email(request.getEmail()));
            after.setEmail(employeeFromDb.getEmail().getValue());
        }

        if (request.getPassword() != null){
            before.setPasswordHash("old_password");
            employeeFromDb.setPasswordHash(
                    new PasswordHash(
                            passwordEncoder.encode(request.getPassword())
                    )
            );
            after.setPasswordHash("new_password");
        }

        if (request.getPosition() != null){
            if (employeeFromDb.getRole() == UserRole.TEACHER){

                Teacher teacher = ((Teacher) employeeFromDb);
                before.setPosition(teacher.getPosition().name());
                teacher.setPosition(
                        Position.fromString(request.getPosition())
                );
                after.setPosition(teacher.getPosition().name());
            }
        }
        approvalService.sendUserUpdateRequest(employeeFromDb, before, after);
    }


    public void deleteEmployee(Long id){

        if (approvalRepository.existsByEmployeeIdAndStatus(id, Status.PENDING)){
            throw new HasPendingRequestException(
                    "Заявка на удаление этого пользователя уже создана",
                    "id",
                    "Введите другой айди"
            );
        }

        BaseEmployee employee = employeeRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException(
                        "Неизвестное айди пользователя",
                        "id",
                        "Попробуйте ввести другое айди"
                )
        );

        approvalService.sendUserDeleteRequest(employee);
    }
}