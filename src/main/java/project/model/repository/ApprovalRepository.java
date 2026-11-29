package project.model.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import project.model.entities.Approval;
import project.model.entities.ApprovalData;
import project.model.entities.enums.Kind;
import project.model.entities.enums.Status;

import java.util.List;


@Repository
public interface ApprovalRepository extends CrudRepository<Approval, Long> {

//    @Query("SELECT a FROM Approval a LEFT JOIN FETCH a.employee LEFT JOIN FETCH a.discipline WHERE a.sent = false ORDER BY a.createdAt ASC")
    List<Approval> findAllBySent(boolean sent);

    Page<Approval> findAllByStatusAndKind(Pageable pageable, Status status, Kind kind);
    Page<Approval> findAllByStatus(Pageable pageable, Status status);
    Page<Approval> findAllByKindIn(Pageable pageable, List<Kind> kinds);
    Page<Approval> findAllByKind(Pageable pageable, Kind kind);

    @Modifying(clearAutomatically = true)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Query("UPDATE Approval a SET a.sent = true WHERE a.id = :id")
    int updateSentTrueById(@Param("id") Long id);

    boolean existsByEmployeeIdAndStatus(Long employeeId, Status status);

    boolean existsByKindAndStatusAndAfter(Kind kind, Status status, ApprovalData after);

    long countByKindAndStatus(Kind kind, Status status);

    List<Approval> findAllByStatus(Status status);



}
