package project.model.services;

import io.jsonwebtoken.lang.Collections;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.model.dto.Hours;
import project.model.dto.response.*;
import project.model.entities.Discipline;
import project.model.entities.employees.BaseEmployee;
import project.model.entities.employees.Teacher;
import project.model.entities.enums.UserRole;
import project.model.exceptions.UserNotFoundException;
import project.model.exceptions.WorkloadConflictException;
import project.model.repository.TeacherRepository;
import project.model.vo.Email;
import project.model.vo.Semester;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final EmployeeService employeeService;
    private final DisciplineService disciplineService;
    private final TeacherRepository teacherRepository;

    private static final int WORKLOAD_LIMIT_HOURS = 900;

    protected Teacher getTeacher(Email email) {
        BaseEmployee employee = employeeService.getEmployee(email);
        return Mapper.castEmployeeToTeacher(employee);
    }

    protected Teacher getTeacher(Long id){
        BaseEmployee employee = employeeService.getEmployee(id);
        return Mapper.castEmployeeToTeacher(employee);
    }

    private List<Teacher> getAllTeachers(){
        return teacherRepository.findAll();
    }

    @Transactional(readOnly = true)
    public WorkLoadResponse getWorkload(UserDetails userDetails, Semester semester) {
        Teacher teacher = getTeacher(new Email(userDetails.getUsername()));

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
                            discipline.getGroups(),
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
                teacher.getAvailableDisciplines().stream().map(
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
    public void saveAvailableDisciplines(UserDetails userDetails, List<Long> disciplineIds) {
        Teacher teacher = getTeacher(new Email(userDetails.getUsername()));

        List<Discipline> disciplines = disciplineService.getDisciplines(disciplineIds);

        if (disciplines.size() != disciplineIds.size()) {
            throw new UserNotFoundException(
                    "Одна или несколько дисциплин с указанными ID не найдены!",
                    "disciplineIds",
                    "Проверьте переданные ID"
            );
        }

        teacher.setAvailableDisciplines(Set.copyOf(disciplines));
    }

    @Transactional
    public void addAvailableDiscipline(UserDetails userDetails, Long disciplineId){
        Teacher teacher = getTeacher(new Email(userDetails.getUsername()));
        Discipline discipline = disciplineService.getDiscipline(disciplineId);
        Set<Discipline> availableDisciplines = teacher.getAvailableDisciplines();
        availableDisciplines.add(discipline);
        teacher.setAvailableDisciplines(availableDisciplines);
    }

    @Transactional
    public void deleteAvailableDiscipline(UserDetails userDetails, Long disciplineId){
        Teacher teacher = getTeacher(new Email(userDetails.getUsername()));

        Discipline discipline = disciplineService.getDiscipline(disciplineId);
        Set<Discipline> availableDisciplines = teacher.getAvailableDisciplines();
        availableDisciplines.remove(discipline);
        teacher.setAvailableDisciplines(availableDisciplines);
    }

    public List<Discipline> validateAssignableDisciplines(Long teacherId, List<Long> disciplineIds){

        Teacher teacher = getTeacher(teacherId);
        List<Discipline> disciplines = disciplineService.getDisciplines(disciplineIds);

        if (disciplines.size() != disciplineIds.size()){
            throw new UserNotFoundException(
                    "Одна или несколько дисциплин с указанными ID не найдены!",
                    "disciplineIds",
                    "Проверьте переданные ID"
            );
        }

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
    public void assignDisciplines(Long teacherId, List<Long> disciplineIds){
        List<Discipline> disciplines = validateAssignableDisciplines(teacherId, disciplineIds);
        Teacher teacher = getTeacher(teacherId);
        for (Discipline discipline : disciplines){
            discipline.setTeacher(teacher);
        }

    }

    @Transactional
    public void removeDisciplineFromAssigned(Long teacherId, Long disciplineId){
        Discipline discipline = disciplineService.getDiscipline(disciplineId);
        Teacher teacher = getTeacher(teacherId);
        List<Discipline> disciplines = teacher.getDisciplines();
        disciplines.remove(discipline);
        teacher.setDisciplines(disciplines);
    }

    public List<Teacher> getAssignableTeachers(Long disciplineId){
        Discipline discipline = disciplineService.getDiscipline(disciplineId);
        if (discipline.getTeacher() != null)
            return List.of();

        return teacherRepository.findAllByAvailableDisciplines_id(disciplineId);
    }


    public List<TeacherDisciplineResponse> getAllDisciplines(UserDetails userDetails){
        Teacher teacher = getTeacher(new Email(userDetails.getUsername()));
        return disciplineService.getAllDisciplines().stream().map(
                discipline -> new TeacherDisciplineResponse(
                        discipline.getId(),
                        discipline.getName(),
                        teacher.getAvailableDisciplines().contains(discipline),
                        discipline.getTeacher() == null
                )
        ).toList();
    }
}
