package project.model.services;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import project.model.dto.request.DisciplineRequest;
import project.model.dto.response.DisciplineResponse;
import project.model.dto.response.TeacherDisciplineResponse;
import project.model.dto.response.TeacherDisciplineResponsePair;
import project.model.dto.response.TeacherResponse;
import project.model.entities.Discipline;
import project.model.entities.employees.Teacher;
import project.model.exceptions.IllegalDuplicateException;
import project.model.exceptions.UserNotFoundException;
import project.model.exceptions.ValidationError;
import project.model.repository.DisciplineRepository;
import project.model.vo.Email;
import project.model.vo.Semester;

import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor
@Service
public class DisciplineService {

    private final DisciplineRepository disciplineRepository;

    public void save(Discipline discipline){
        if (discipline.getId() != null)
            throw new IllegalDuplicateException(
                    "Нельзя создать уже существующую дисциплину!",
                    "id",
                    "id != null"
            );
        disciplineRepository.save(discipline);
    }

    public void update(Discipline discipline, Long id){
        if (! disciplineRepository.existsById(id)){
            throw new UserNotFoundException(
                    "Такая дисциплина не найдена!",
                    "id",
                    "Введите другой айди"
            );
        }
        disciplineRepository.save(discipline);
    }

    public void delete(Long disciplineId){
        Discipline discipline = getDiscipline(disciplineId);
        disciplineRepository.delete(discipline);
    }

    public Discipline getDiscipline(Long id){
        return disciplineRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException(
                        "Дисциплины с таким айди не существует!",
                        "disciplineId",
                        "Введите другой айди"
                )
        );
    }

    public List<Discipline> getAllDisciplines(){
        return (List<Discipline>) disciplineRepository.findAll();
    }

    public List<Discipline> getDisciplines(List<Long> disciplineIds){
        return (List<Discipline>) disciplineRepository.findAllById(disciplineIds);
    }

    /// По идее должна быть оценка критериев - но делать не буду: лишние дто + это обязанность умр-щка самого
    public List<TeacherDisciplineResponsePair> getAssignedDisciplines(Semester semester){

        List<Discipline> disciplines = semester != null ? disciplineRepository.findAllBySemester(
                semester
        ) : (List<Discipline>) disciplineRepository.findAll();


        return disciplines.stream().map( discipline ->
                new TeacherDisciplineResponsePair(
                        new DisciplineResponse(
                                discipline.getId(),
                                discipline.getName(),
                                discipline.getTotalHours(),
                                discipline.getTeacher() != null
                        ),
                        discipline.getTeacher() == null ?  null : new TeacherResponse(
                                discipline.getTeacher().getId(),
                                discipline.getTeacher().getFullName(),
                                discipline.getTeacher().getPosition().name()
                        )
                )
        ).toList();
    }


}
