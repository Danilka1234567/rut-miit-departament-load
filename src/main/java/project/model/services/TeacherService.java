package project.model.services;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.model.dto.Hours;
import project.model.dto.response.DisciplineResponse;
import project.model.dto.response.WorkLoadResponse;
import project.model.entities.Discipline;
import project.model.entities.employees.Teacher;
import project.model.exceptions.UserNotFoundException;
import project.model.exceptions.ValidationError;
import project.model.repository.DisciplineRepository;
import project.model.repository.EmployeeRepository;
import project.model.vo.Email;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final EmployeeRepository employeeRepository;
    private final DisciplineRepository disciplineRepository;

    private Teacher getCurrentTeacher(UserDetails userDetails) {
        var employee = employeeRepository.findByEmail(new Email(userDetails.getUsername()))
                .orElseThrow(() -> new UserNotFoundException(
                        "Пользователь с таким email не существует!",
                        "email",
                        "Введите другой email"
                ));

        if (!(employee instanceof Teacher teacher)) {
            throw new UserNotFoundException(
                    "Пользователь не является преподавателем!",
                    "role",
                    "Доступ запрещен"
            );
        }
        return teacher;
    }

    @Transactional(readOnly = true)
    public WorkLoadResponse getWorkload(UserDetails userDetails, int semester) {

        if (semester <= 0)
            throw new ValidationError(
                    "Порядковый номер семестра начинается с 1!",
                    "semester",
                    "Введите правильное значение"
            );

        Teacher teacher = getCurrentTeacher(userDetails);
        List<Discipline> disciplines = teacher.getDisciplines().stream().filter(
                discipline -> discipline.getSemester() == semester
        ).toList();
        int totalHours = disciplines.stream().mapToInt(Discipline::getTotalHours).sum();
        int disciplinesCount = disciplines.size();
        long groupsCount = disciplines.stream().mapToInt(discipline -> discipline.getGroups().size()).sum();
        List<WorkLoadResponse.Dto> dtos = new ArrayList<>();
        disciplines.forEach(discipline -> {
            dtos.add(new WorkLoadResponse.Dto(
                            new DisciplineResponse(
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
                semester,
                totalHours,
                disciplinesCount,
                groupsCount,
                dtos
        );
    }


    public List<DisciplineResponse> getDisciplines(UserDetails userDetails) {

        Teacher teacher = getCurrentTeacher(userDetails);
        List<Discipline> disciplines = ((List<Discipline>) disciplineRepository.findAll());

        List<DisciplineResponse> disciplineResponses = new ArrayList<>();
        disciplines.forEach(discipline ->
                disciplineResponses.add(new DisciplineResponse(
                        discipline.getId(),
                        discipline.getName(),
                        teacher.getId().equals(discipline.getTeacher().getId()),
                        false
                ))
        );

        return disciplineResponses;
    }


    @Transactional
    public void saveDisciplines(UserDetails userDetails, List<Long> disciplineIds) {
        Teacher teacher = getCurrentTeacher(userDetails);


        List<Discipline> disciplines = (List<Discipline>) disciplineRepository.findAllById(disciplineIds);


        if (disciplines.size() != disciplineIds.size()) {
            throw new UserNotFoundException(
                    "Одна или несколько дисциплин с указанными ID не найдены!",
                    "disciplineIds",
                    "Проверьте переданные ID"
            );
        }

        disciplines.forEach(discipline -> discipline.setTeacher(teacher));
    }

}
