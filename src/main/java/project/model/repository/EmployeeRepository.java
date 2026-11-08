package project.model.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import project.model.entities.employees.BaseEmployee;
import project.model.entities.employees.Teacher;
import project.model.entities.enums.Status;
import project.model.vo.Email;
import project.model.vo.PhoneNumber;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<BaseEmployee, Long> {

    Page<BaseEmployee> findAllByStatus(Pageable pageable, Status status);
    Optional<BaseEmployee> findByEmail(Email email);
    boolean existsByEmail(Email email);
    boolean existsByPhoneNumber(PhoneNumber phoneNumber);
    List<BaseEmployee> findAllByRole(String role);

}
