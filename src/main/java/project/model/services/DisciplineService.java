package project.model.services;

import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.model.dto.request.DisciplineRequest;
import project.model.dto.response.*;
import project.model.entities.Approval;
import project.model.entities.Discipline;
import project.model.entities.employees.Teacher;
import project.model.exceptions.IllegalDuplicateException;
import project.model.exceptions.UserNotFoundException;
import project.model.exceptions.ValidationError;
import project.model.repository.DisciplineRepository;
import project.model.vo.Email;
import project.model.vo.Semester;

import java.util.*;

@RequiredArgsConstructor
@Service
public class DisciplineService {

    private final DisciplineRepository disciplineRepository;

    @Transactional
    public void save(DisciplineRequest request){
        save(Mapper.mapRequestToDiscipline(request));
    }

    @Transactional
    protected void save(Discipline discipline){
        if (discipline.getId() != null)
            throw new IllegalDuplicateException(
                    "Нельзя создать уже существующую дисциплину!",
                    "id",
                    "id != null"
            );
        disciplineRepository.save(discipline);
    }

    @Transactional
    public void update(DisciplineRequest request, Long id){
        Discipline disciplineFromDb = getDiscipline(id);

        Semester semester = null;
        if (! disciplineFromDb.getSemester().equals(new Semester(request.getSemester()))){
            semester = new Semester(request.getSemester());
        }

        String name = request.getName() != null ? request.getName() : disciplineFromDb.getName();
        boolean isHoursChanged = request.getHours() != null;

        if (semester != null)
            disciplineFromDb.setSemester(semester);

        disciplineFromDb.setName(name);

        if (isHoursChanged){
            disciplineFromDb.setPracticeHours(request.getHours().practice());
            disciplineFromDb.setLectureHours(request.getHours().lecture());
            disciplineFromDb.setPracticeHours(request.getHours().practice());
        }
    }

    @Transactional
    protected void update(Discipline discipline, Long id){
        discipline.setId(id);
        disciplineRepository.save(discipline);
    }

    @Transactional
    public void delete(Long disciplineId){
        Discipline discipline = getDiscipline(disciplineId);
        disciplineRepository.delete(discipline);
    }

    protected Discipline getDiscipline(Long id){
        return disciplineRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException(
                        "Дисциплины с таким айди не существует!",
                        "disciplineId",
                        "Введите другой айди"
                )
        );
    }

    public DisciplinePageResponse getAllDisciplines(String query, int limit, int offset){
        int safeLimit = Math.max(limit, 1);
        int safeOffset = Math.max(offset, 0);
        int pageNumber = safeOffset / safeLimit;
        Pageable pageable = PageRequest.of(pageNumber, safeLimit);

        long totalCount = disciplineRepository.count();

        List<DisciplineResponse> items = (query == null ?
                disciplineRepository.findAll(pageable) :
                disciplineRepository.findAllByNameContaining(query, pageable))
                .map(Mapper::mapDisciplineToResponse).stream().toList();

        return new DisciplinePageResponse(
                totalCount,
                items
        );
    }

    @Transactional
    protected void saveAvailableDisciplines(Approval approval) {
        Teacher teacher = (Teacher) approval.getEmployee();

        List<Long> disciplineIds = new ArrayList<>();
        approval.getAfter().getAvailableDisciplineDataList().forEach( d ->
                disciplineIds.add(d.disciplineId())
        );

        List<Discipline> disciplines = getDisciplines(disciplineIds);
        teacher.setAvailableDisciplines(Set.copyOf(disciplines));
    }

    protected List<Discipline> getAllDisciplines(){
        return disciplineRepository.findAll();
    }

    protected List<Discipline> getAllDisciplines(Semester semester){
        return disciplineRepository.findAllBySemester(semester);
    }

    protected List<Discipline> getDisciplines(List<Long> disciplineIds){

        List<Discipline> assignedDisciplines = disciplineRepository.findAllById(disciplineIds);
        if (assignedDisciplines.size() != disciplineIds.size()){
            List<Long> foundIds = assignedDisciplines.stream().map(
                    Discipline::getId
            ).toList();

            List<Long> missedDisciplineIds = disciplineIds.stream().filter(
                    id -> ! foundIds.contains(id)
            ).toList();

            StringBuilder formattedIds = new StringBuilder();
            formattedIds.append("{");
            missedDisciplineIds.forEach(id -> {
                formattedIds.append(id);
                formattedIds.append(",");
            });
            formattedIds.deleteCharAt(formattedIds.length() - 1);
            formattedIds.append("}");
            throw new UserNotFoundException(
                    "Не удалось найти некоторые дисциплины",
                    "Айди потерянных дисциплин: " +  formattedIds,
                    "Введите другие айди"
            );
        }

        return assignedDisciplines;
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
