package project.model.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.model.dto.Hours;
import project.model.dto.request.EmployeeRequest;
import project.model.dto.response.*;
import project.model.entities.*;
import project.model.entities.employees.BaseEmployee;
import project.model.entities.employees.Teacher;
import project.model.entities.enums.Kind;
import project.model.entities.enums.Position;
import project.model.entities.enums.Status;
import project.model.entities.enums.UserRole;
import project.model.exceptions.UserNotFoundException;
import project.model.exceptions.ValidationError;
import project.model.exceptions.WorkloadConflictException;
import project.model.repository.TeacherRepository;
import project.model.vo.*;

import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class TeacherService {

    private final EmployeeService employeeService;
    private final DisciplineService disciplineService;
    private final TeacherRepository teacherRepository;
    private final PasswordEncoder passwordEncoder;
    private final ApprovalService approvalService;

    private static final int WORKLOAD_LIMIT_HOURS = 900;

    @Transactional
    public void sendAvailableDisciplinesChangeApproval(List<Long> disciplineIds, UserDetails userDetails){
        Teacher teacher = getTeacher(userDetails);
        List<Discipline> disciplines = disciplineService.getDisciplines(disciplineIds);

        List<AvailableDisciplineData> before = teacher.getAvailableDisciplines().stream()
                .map(Mapper::mapDisciplineToData).toList();

        List<AvailableDisciplineData> after = disciplines.stream()
                .map(Mapper::mapDisciplineToData).toList();

        Approval approval = new Approval(
                Kind.AVAILABLE_DISCIPLINE_CHANGE,
                Status.PENDING,
                null,
                teacher,
                ApprovalData.availableDisciplineChangeData(before),
                ApprovalData.availableDisciplineChangeData(after)
        );

        approvalService.saveAndPublishEvent(approval);
    }

    @Transactional
    public void saveTeacher(EmployeeRequest request){
        if (request.getFullName() == null)
            throw new ValidationError(
                    "Нельзя создать преподавателя без ФИО!",
                    "fullName = null",
                    "Попробуйте снова"
            );

        Password rawPassword = new Password(request.getPassword());
        PasswordHash passwordHash = new PasswordHash(passwordEncoder.encode(rawPassword.getValue()));
        PhoneNumber phone = new PhoneNumber(request.getPhone());
        Email email = new Email(request.getEmail());
        Position position = Position.fromString(request.getPosition());
        Teacher teacher = new Teacher(
                request.getFullName(),
                passwordHash,
                email,
                phone,
                position
        );
        teacherRepository.save(teacher);
    }

    @Transactional
    public void updateTeacher(EmployeeRequest request, Long id){
        Teacher teacherFromDb = getTeacher(id);

        String fullName = request.getFullName() != null ? request.getFullName() : teacherFromDb.getFullName();
        Password password = request.getPassword() != null ? new Password(request.getPassword()) : null;
        PasswordHash passwordHash = password != null ?
                new PasswordHash(passwordEncoder.encode(password.getValue())) : teacherFromDb.getPasswordHash();
        PhoneNumber phoneNumber = request.getPhone() != null ?
                new PhoneNumber(request.getPhone()) : teacherFromDb.getPhoneNumber();
        Email email = request.getEmail() != null ? new Email(request.getEmail()) : teacherFromDb.getEmail();
        Position position = request.getPosition() != null ?
                Position.fromString(request.getPosition()) : teacherFromDb.getPosition();

        teacherFromDb.setFullName(fullName);
        teacherFromDb.setPasswordHash(passwordHash);
        teacherFromDb.setPhoneNumber(phoneNumber);
        teacherFromDb.setEmail(email);
        teacherFromDb.setPosition(position);
    }

    @Transactional
    public void deleteTeacher(Long id){
        if (! teacherRepository.existsById(id)){
            throw new UserNotFoundException(
                    "Такой преподаватель не найден!",
                    "id = " + id,
                    "Попробуйте найти другого"
            );
        };
        teacherRepository.deleteById(id);
    }

    protected Teacher getTeacher(Email email) {
        BaseEmployee employee = employeeService.getEmployee(email);
        return Mapper.castEmployeeToTeacher(employee);
    }

    protected Teacher getTeacher(Long id){
        BaseEmployee employee = employeeService.getEmployee(id);
        return Mapper.castEmployeeToTeacher(employee);
    }

    private Teacher getTeacher(UserDetails userDetails){
        return getTeacher(new Email(userDetails.getUsername()));
    }

    private List<Teacher> getAllTeachers(){
        return teacherRepository.findAll();
    }

    @Transactional(readOnly = true)
    public WorkLoadResponse getWorkload(UserDetails userDetails, Semester semester) {
        Teacher teacher = getTeacher(userDetails);

        List<Discipline> disciplines = teacher.getDisciplines().stream().filter(
                discipline -> discipline.getSemester().equals(semester)
        ).toList();

        int totalHours = disciplines.stream().mapToInt(Discipline::getTotalHours).sum();
        int disciplinesCount = disciplines.size();
        long groupsCount = disciplines.stream().mapToInt(discipline -> discipline.getGroups().size()).sum();

        List<WorkLoadResponse.Dto> dtos = new ArrayList<>();
        disciplines.forEach(discipline -> {
            dtos.add(new WorkLoadResponse.Dto(
                            new TeacherDisciplineResponse(
                                    discipline.getId(),
                                    discipline.getName(),
                                    null,
                                    null
                            ),
                            discipline.getGroups().stream().map(Group::getName).toList(),
                            new Hours(
                                    discipline.getLectureHours(),
                                    discipline.getPracticeHours(),
                                    discipline.getLabHours(),
                                    discipline.getTotalHours()
                            )
                    )
            );
        });

        return new WorkLoadResponse(
                semester.getValue(),
                totalHours,
                disciplinesCount,
                groupsCount,
                dtos
        );
    }

    private static TeacherWorkloadResponse countWorkload(Teacher teacher){
        int totalHours = teacher.getDisciplines().stream().mapToInt(
                Discipline::getTotalHours
        ).sum();

        return new TeacherWorkloadResponse(
                new TeacherResponse(
                        teacher.getId(),
                        teacher.getFullName(),
                        teacher.getPosition().name()
                ),
                new Load(
                        totalHours,
                        WORKLOAD_LIMIT_HOURS
                ),
                teacher.getDisciplines().stream().map(
                        (discipline -> new DisciplineResponse(
                                discipline.getId(),
                                discipline.getName(),
                                discipline.getTotalHours(),
                                discipline.getTeacher() != null &&
                                        ! (Objects.equals(discipline.getTeacher(), teacher))
                                )
                            )
                ).toList()
        );
    }

    public List<TeacherWorkloadResponse> getAllWorkloads(){
        List<Teacher> teachers = getAllTeachers();

        List<TeacherWorkloadResponse> workloadResponses = new ArrayList<>();
        for (Teacher teacher : teachers){
            workloadResponses.add(countWorkload(teacher));
        }

        return workloadResponses;
    }

    public TeacherWorkloadResponse getWorkload(long teacherId){
         Teacher teacher = getTeacher(teacherId);
         return countWorkload(teacher);
    }

    @Transactional
    public void addAvailableDiscipline(UserDetails userDetails, Long disciplineId){
        Teacher teacher = getTeacher(userDetails);
        Discipline discipline = disciplineService.getDiscipline(disciplineId);
        Set<Discipline> availableDisciplines = teacher.getAvailableDisciplines();
        availableDisciplines.add(discipline);
        teacher.setAvailableDisciplines(availableDisciplines);
    }

    @Transactional
    public void deleteAvailableDiscipline(UserDetails userDetails, Long disciplineId){
        Teacher teacher = getTeacher(userDetails);

        Discipline discipline = disciplineService.getDiscipline(disciplineId);
        Set<Discipline> availableDisciplines = teacher.getAvailableDisciplines();
        availableDisciplines.remove(discipline);
        teacher.setAvailableDisciplines(availableDisciplines);
    }

    public List<Discipline> validateAssignableDisciplines(Long teacherId, List<Long> disciplineIds){

        Teacher teacher = getTeacher(teacherId);
        List<Discipline> disciplines = disciplineService.getDisciplines(disciplineIds);
        Set<Discipline> availableDisciplines = teacher.getAvailableDisciplines();
        for (Discipline discipline : disciplines){

            if (discipline.getTeacher() != null && !Objects.equals(discipline.getTeacher(), teacher))
                throw new WorkloadConflictException(
                        "Дисциплина с названием %s уже закреплена за другим преподавателем! ФИО: %s".formatted(
                                discipline.getName(), discipline.getTeacher().getFullName()
                        ),
                        "Discipline",
                        "Введите другую дисциплину"
                );

            if (! availableDisciplines.contains(discipline))
                throw new WorkloadConflictException(
                        "Дисциплину  '%s' не может вести преподаватель с ФИО: %s".formatted(
                                discipline.getName(),
                                teacher.getFullName()),
                        "Discipline",
                        "Выберите другую дисциплину"
                );
        }

        List<Discipline> assignedDisciplines = teacher.getDisciplines();

        int totalRequestHours = disciplines.stream().mapToInt(Discipline::getTotalHours).sum();
        int currentTotalHours = assignedDisciplines.stream()
                .mapToInt(Discipline::getTotalHours)
                .sum();


        if (totalRequestHours + currentTotalHours > WORKLOAD_LIMIT_HOURS)
            throw new WorkloadConflictException(
                    "Превышена нагрузка на %d часов".formatted(
                            totalRequestHours + currentTotalHours - WORKLOAD_LIMIT_HOURS
                    ),
                    "load",
                    "Заполните форму заново"
            );

        return disciplines;
    }

    @Transactional
    public void changeAssignedDisciplines(Long teacherId, List<Long> newDisciplineIds) {

        if (newDisciplineIds == null) {
            newDisciplineIds = Collections.emptyList();
        }

        Teacher teacher = getTeacher(teacherId);
        List<Discipline> currentDisciplines = teacher.getDisciplines();


        Set<Long> currentDisciplineIds = currentDisciplines.stream()
                .map(Discipline::getId)
                .collect(Collectors.toSet());


        final List<Long> finalNewDisciplineIds = newDisciplineIds;
        List<Discipline> toRemove = currentDisciplines.stream()
                .filter(d -> ! finalNewDisciplineIds.contains(d.getId()))
                .toList();

        for (Discipline discipline : toRemove) {
            discipline.setTeacher(null);
            currentDisciplines.remove(discipline);
        }

        List<Long> toAddIds = newDisciplineIds.stream()
                .filter(id -> !currentDisciplineIds.contains(id))
                .collect(Collectors.toList());

        if (!toAddIds.isEmpty()) {
            List<Discipline> toAdd = validateAssignableDisciplines(teacherId, toAddIds);
            for (Discipline discipline : toAdd) {
                discipline.setTeacher(teacher);
                currentDisciplines.add(discipline);
            }
        }

        log.info("Successfully updated disciplines for teacher {}. Added: {}, Removed: {}",
                teacherId, toAddIds.size(), toRemove.size());
    }


//    @Transactional
//    public void changeAssignedDisciplines(Long teacherId, List<Long> disciplineIds){
//        Teacher teacher = getTeacher(teacherId);
//        log.info(String.valueOf(teacher.getDisciplines().size()));
//        boolean isDeleteQuery = disciplineIds.size() < teacher.getDisciplines().size();
//        if (! isDeleteQuery){
//            List<Discipline> disciplines = validateAssignableDisciplines(teacherId, disciplineIds);
//            for (Discipline discipline : disciplines){
//                discipline.setTeacher(teacher);
//            }
//
//        }else {
//            log.info("else case is working!");
//            removeDisciplinesFromAssigned(teacher, disciplineIds);
//        }
//    }




//    @Transactional
//    public void removeDisciplinesFromAssigned(Teacher teacher, List<Long> disciplineIds){
//        List<Discipline> disciplinesToRemove = disciplineService.getDisciplines(disciplineIds);
//        List<Discipline> assignedDisciplines = teacher.getDisciplines();
//
//        StringBuilder removeDisciplineIds = new StringBuilder();
//        removeDisciplineIds.append("{");
//        disciplinesToRemove.forEach(
//                discipline -> {
//                    removeDisciplineIds.append(discipline.getId());
//                    removeDisciplineIds.append(",");
//                }
//        );
//        removeDisciplineIds.append("}");
//
//        StringBuilder assignedDisciplinesIds = new StringBuilder();
//        removeDisciplineIds.append("{");
//        assignedDisciplines.forEach(
//                discipline -> {
//                    assignedDisciplinesIds.append(discipline.getId());
//                    assignedDisciplinesIds.append(",");
//                }
//        );
//        removeDisciplineIds.append("}");
//
//        log.info("assignedDisciplineIds: %s + \n disciplineToRemoveIds: %s".formatted(
//                assignedDisciplinesIds, removeDisciplineIds
//        ));
//
//        for (Discipline assignedDiscipline : assignedDisciplines){
//            if (disciplinesToRemove.contains(assignedDiscipline)){
//                log.info("Происходит удаление дисциплины!");
//                assignedDisciplines.remove(assignedDiscipline);
//                assignedDiscipline.setTeacher(null);
//                disciplineService.update(assignedDiscipline, assignedDiscipline.getId());
//            }
//        }
//        teacher.setDisciplines(assignedDisciplines);
//        teacherRepository.save(teacher);
//    }

    public List<Teacher> getAssignableTeachers(Long disciplineId){
        Discipline discipline = disciplineService.getDiscipline(disciplineId);
        if (discipline.getTeacher() != null)
            return List.of();

        return teacherRepository.findAllByAvailableDisciplines_id(disciplineId);
    }


    private List<TeacherDisciplineResponse> getAllDisciplines(Teacher teacher){
        return disciplineService.getAllDisciplines().stream().map(
                discipline -> new TeacherDisciplineResponse(
                        discipline.getId(),
                        discipline.getName(),
                        teacher.getAvailableDisciplines().contains(discipline),
                        discipline.getTeacher() == null
                )
        ).toList();
    }

    public List<TeacherDisciplineResponse> getAllDisciplines(UserDetails userDetails){
        return getAllDisciplines(getTeacher(userDetails));
    }

    public List<TeacherDisciplineResponse> getAllDisciplines(Long teacherId){
        return getAllDisciplines(getTeacher(teacherId));
    }
}
