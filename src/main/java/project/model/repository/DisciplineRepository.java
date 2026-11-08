package project.model.repository;

import org.springframework.data.repository.CrudRepository;
import project.model.entities.Discipline;
import project.model.entities.employees.Teacher;
import project.model.vo.Semester;

import java.util.List;

public interface DisciplineRepository extends CrudRepository<Discipline, Long> {

    List<Discipline> findAllBySemester(Semester semester);
}
