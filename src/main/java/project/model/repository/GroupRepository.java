package project.model.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import project.model.entities.Group;

@Repository
public interface GroupRepository extends JpaRepository<Group, Long> {

        Page<Group> findByNameContaining(String query, Pageable pageable);

}
