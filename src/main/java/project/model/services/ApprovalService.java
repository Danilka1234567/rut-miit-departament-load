package project.model.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.model.dto.PendingEmployeeData;
import project.model.entities.Approval;
import project.model.entities.employees.BaseEmployee;
import project.model.entities.enums.Kind;
import project.model.entities.enums.Statuses;
import project.model.events.ApprovalCreatedEvent;
import project.model.repository.ApprovalRepository;

@Service
@RequiredArgsConstructor
public class ApprovalService {

    private final ApprovalRepository approvalRepository;
    private final ApplicationEventPublisher publisher;
    private final ObjectMapper objectMapper;

    @Transactional
    protected void sendUserCreateRequest(PendingEmployeeData employeeData){

        Approval approval = new Approval(
                Kind.USER_CREATE,
                Statuses.PENDING_CREATE,
                null,
                null,
                null,
                employeeData
        );

        Approval approvalWithId = approvalRepository.save(approval);
        publishEvent(approvalWithId);
    }


    @Transactional
    protected void sendUserDeleteRequest(BaseEmployee employee){
        Approval approval = new Approval(
                Kind.USER_DELETE,
                Statuses.PENDING_DELETE,
                null,
                employee,
                null,
                null
        );

        Approval approvalWithId = approvalRepository.save(approval);
        publishEvent(approvalWithId);
    }


    @Transactional
    protected void sendUserUpdateRequest(BaseEmployee employee, PendingEmployeeData before,
                                         PendingEmployeeData after){

        Approval approval = new Approval(
                Kind.USER_UPDATE,
                Statuses.PENDING_UPDATE,
                null,
                employee,
                before,
                after
        );

        Approval approvalWithId = approvalRepository.save(approval);
        publishEvent(approvalWithId);
    }

    private boolean publishEvent(Approval approvalWithId){

        if (approvalWithId.getId() == null)
            return false;

        publisher.publishEvent(new ApprovalCreatedEvent(
                approvalWithId.getId(),
                approvalWithId.getKind().name(),
                approvalWithId.getEmployee() != null ? approvalWithId.getEmployee().getId() : null,
                approvalWithId.getDiscipline() != null ? approvalWithId.getDiscipline().getId() : null,
                approvalWithId.getBefore(),
                approvalWithId.getAfter()
        ));

        return true;
    }
}
