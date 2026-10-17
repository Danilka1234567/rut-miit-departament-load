package project.model.services;


import lombok.AllArgsConstructor;
import lombok.NonNull;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.model.dto.response.EmployeePageResponse;
import project.model.dto.response.EmployeeResponse;
import project.model.dto.request.EmployeeRequest;
import project.model.entities.employees.BaseEmployee;
import project.model.entities.employees.Teacher;
import project.model.entities.enums.Position;
import project.model.entities.enums.Statuses;
import project.model.entities.enums.UserRole;
import project.model.exceptions.IllegalDuplicateException;
import project.model.exceptions.UserNotFoundException;
import project.model.repository.EmployeeRepository;
import project.model.vo.Email;
import project.model.vo.Password;
import project.model.vo.PasswordHash;
import project.model.vo.PhoneNumber;

@Service
@AllArgsConstructor
public class AdminService {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    ///to-do:
    /// 1. Логику отправки на утверждение зав. кафедры
    /// 2. Добавить выброс ошибки HAS_PENDING_REQUEST
    /// 3. Переделать нахуй на Try-Than-Sorry паттерн, какой ты блять мудак а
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

        employeeRepository.save(employee);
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

    public EmployeePageResponse getEmployeesPage(Pageable pageable, Statuses status){
        Page<BaseEmployee> employees = employeeRepository.findAllByStatus(pageable, status);
        return new EmployeePageResponse(
                employees.stream()
                        .map(Mapper::mapEmployeeToResponse)
                        .toList()
        );
    }


    /// to-do: добавить подтверждение через зав. кафедры бляяяяяяяяяяяяяяяяяяяяяяяяяяьб
    public void updateEmployeeInfo(EmployeeRequest request, Long id){
        BaseEmployee employeeFromDb = employeeRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException(
                        "Пользователь с таким айди не найден",
                        "id",
                        "Введите другой айди"
                )
        );

        if (request.getFullName() != null){
            employeeFromDb.setFullName(request.getFullName());
        }

        if (request.getPhone() != null){
            if (employeeRepository.existsByPhoneNumber(new PhoneNumber(request.getPhone()))){
                throw new IllegalDuplicateException(
                        "Пользователь с таким номером телефона уже есть в бд",
                        "phone",
                        "Введите другой номер"
                );
            }
            employeeFromDb.setPhoneNumber(new PhoneNumber(request.getPhone()));
        }

        if (request.getEmail() != null){
            if (employeeRepository.existsByEmail(new Email(request.getEmail()))){
                throw new IllegalDuplicateException(
                        "Пользователь с такой почтой уже существует в бд",
                        "email",
                        "Введите другуб почту"
                );
            }
            employeeFromDb.setEmail(new Email(request.getEmail()));
        }

        if (request.getPassword() != null){
            employeeFromDb.setPasswordHash(
                    new PasswordHash(
                            passwordEncoder.encode(request.getPassword())
                    )
            );
        }

        if (request.getPosition() != null){
            if (employeeFromDb.getRole() == UserRole.TEACHER){
                ((Teacher) employeeFromDb).setPosition(
                        Position.fromString(request.getPosition())
                );
            }
        }

        employeeRepository.save(employeeFromDb);
    }

    /// to-do: добавить подтверждение зав. кафедрой
    public void deleteEmployee(Long id){
        BaseEmployee employee = employeeRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException(
                        "Неизвестное айди пользователя",
                        "id",
                        "Попробуйте ввести другое айди"
                )
        );
        employeeRepository.delete(employee);
    }
}


