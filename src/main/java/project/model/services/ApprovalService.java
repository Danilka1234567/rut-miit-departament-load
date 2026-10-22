package project.model.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.model.dto.ApprovalCreatedDto;
import project.model.dto.PendingEmployeeData;
import project.model.entities.Approval;
import project.model.entities.employees.BaseEmployee;
import project.model.entities.enums.Kind;
import project.model.entities.enums.Statuses;
import project.model.exceptions.HasPendingRequestException;
import project.model.repository.ApprovalRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ApprovalService {

    private final ApprovalRepository approvalRepository;
    private final ApplicationEventPublisher publisher;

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

        List<Approval> userCreatePendingApprovals = approvalRepository.findAllByStatusAndKind(
                Statuses.PENDING_CREATE, Kind.USER_CREATE
        );


        if (userCreatePendingApprovals.contains(approval)){
            throw new HasPendingRequestException(
                    "Заявка на создание такого пользователя уже создана!",
                    "approval",
                    "Введите новую заявку на создание"
            );
        }

        approvalRepository.save(approval);
        publishEvent(approval);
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


        if (approvalRepository.existsByEmployeeIdAndStatus(
                employee.getId(), approval.getStatus()
        )){
            throw new HasPendingRequestException(
                    "На этого пользователя уже есть неодобренный заявки. Дождитесь ответа от зав. кафедры",
                    "approval",
                    "Создайте заявку на другого пользователя или дождитесь, пока примут эту"
            );
        }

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

        if (approvalRepository.existsByEmployeeIdAndStatus(
                employee.getId(), approval.getStatus()
        )){
            throw new HasPendingRequestException(
                    "На этого пользователя уже есть неодобренный заявки. Дождитесь ответа от зав. кафедры",
                    "approval",
                    "Создайте заявку на другого пользователя или дождитесь, пока примут эту"
            );
        }

        Approval approvalWithId = approvalRepository.save(approval);
        publishEvent(approvalWithId);
    }

    @Transactional
    private boolean publishEvent(Approval approvalWithId){

        if (approvalWithId.getId() == null)
            return false;

        publisher.publishEvent(new ApprovalCreatedDto(
                approvalWithId.getId(),
                approvalWithId.getKind().name(),
                new EventPushService.ApprovalPushDto(
                        approvalWithId.getStatus().name(),
                        approvalWithId.getCreatedAt(),
                        approvalWithId.getEmployee() != null ? PendingEmployeeData.fromEmployee(
                                approvalWithId.getEmployee()
                        ) : null,
                        approvalWithId.getBefore(),
                        approvalWithId.getAfter()
                )
            )
        );

        return true;
    }

}
