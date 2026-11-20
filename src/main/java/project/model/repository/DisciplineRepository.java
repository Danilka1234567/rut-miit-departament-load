package project.model.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import project.model.entities.Discipline;
import project.model.entities.employees.Teacher;
import project.model.vo.Semester;

import java.util.List;

public interface DisciplineRepository extends JpaRepository<Discipline, Long> {

    List<Discipline> findAllBySemester(Semester semester);

    Page<Discipline> findAllByNameContaining(String query, Pageable pageable);

}
