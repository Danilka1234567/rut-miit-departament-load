package project.model.services;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.model.dto.response.ApprovalResponse;
import project.model.dto.response.ApprovalsCounterResponse;
import project.model.dto.response.ApprovalsPageResponse;
import project.model.entities.Approval;
import project.model.entities.employees.BaseEmployee;
import project.model.entities.enums.Kind;
import project.model.entities.enums.Status;
import project.model.entities.enums.UserRole;
import project.model.exceptions.HasPendingRequestException;
import project.model.exceptions.UserNotFoundException;
import project.model.exceptions.ValidationError;
import project.model.repository.ApprovalRepository;
import project.model.vo.Email;

import java.util.Collection;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ApprovalService {

    private final ApprovalRepository approvalRepository;
    private final ApplicationEventPublisher publisher;
    private final EmployeeService employeeService;
    private final DisciplineService disciplineService;

    @Transactional
    protected void saveAndPublishEvent(Approval approval){

        if (approval.getKind() == Kind.USER_CREATE){
            if (approvalRepository.existsByKindAndStatusAndAfter(
                    Kind.USER_CREATE,
                    Status.PENDING,
                    approval.getAfter()
            )){
                throw new HasPendingRequestException(
                        "Заявка на создание такого пользователя уже создана!",
                        "approval",
                        "Введите новую заявку на создание"
                );
            }

        }else if (approval.getKind() == Kind.USER_UPDATE || approval.getKind() == Kind.USER_DELETE){
            if (approvalRepository.existsByEmployeeIdAndStatus(
                    approval.getEmployee().getId(), approval.getStatus()
            )){
                throw new HasPendingRequestException(
                        "На этого пользователя уже есть неодобренный заявки. Дождитесь ответа от зав. кафедры",
                        "approval",
                        "Создайте заявку на другого пользователя или дождитесь, пока примут эту"
                );
            }
        }

        Approval approvalWithId = approvalRepository.save(approval);

//        if (approval.getAfter() != null){
//            approval.getAfter().setPasswordHash(null);
//        }

        publishEvent(approvalWithId);
    }


    @Transactional
    protected boolean publishEvent(Approval approvalWithId){
        if (approvalWithId.getId() == null)
            return false;

        publisher.publishEvent(Mapper.mapApprovalToResponse(approvalWithId));
        return true;
    }

    private boolean hasRole(Collection<? extends GrantedAuthority> authorities, UserRole role) {
        return authorities.stream()
                .anyMatch(a -> a.getAuthority().equals(role.getAuthority()));
    }

    private List<Kind> getKindsByRole(Collection<? extends GrantedAuthority> authorities) {
        if (hasRole(authorities, UserRole.DEAN)) {
            return UserRole.DEAN.getAvailableApprovalKinds();
        } else if (hasRole(authorities, UserRole.UMR)) {
            return UserRole.UMR.getAvailableApprovalKinds();
        }
        return List.of();
    }

    public ApprovalsPageResponse getApprovalsPage(Status status, Kind kind, int limit, int offset,
                                                  Collection<? extends GrantedAuthority> authorities){
        int safeLimit = Math.max(limit, 1);
        int safeOffset = Math.max(offset, 0);

        int pageSize = safeOffset / safeLimit;
        Pageable pageable = PageRequest.of(pageSize, safeLimit);

        Page<Approval> approvalPage;

        if (kind != null && status != null)
            approvalPage = approvalRepository.findAllByStatusAndKind(pageable, status, kind);
        else if (kind != null)
            approvalPage = approvalRepository.findAllByKind(pageable, kind);
        else if (status != null)
            approvalPage = approvalRepository.findAllByStatus(pageable, status);
        else
            approvalPage = approvalRepository.findAllByKindIn(pageable, getKindsByRole(authorities));


        List<ApprovalResponse> items = approvalPage.map(Mapper::mapApprovalToResponse).stream().toList();
        return new ApprovalsPageResponse(
            items.size(),
            items
        );
    }

    public ApprovalsCounterResponse getApprovalsCount(UserDetails userDetails){

        BaseEmployee employee =  employeeService.getEmployee(new Email(userDetails.getUsername()));

        long createCount = approvalRepository.countByKindAndStatus(
                employee.getRole() == UserRole.DEAN ?
                        Kind.USER_CREATE : Kind.DISCIPLINE_CREATE,
                Status.PENDING
                );
        long deleteCount = approvalRepository.countByKindAndStatus(
                employee.getRole() == UserRole.DEAN ?
                Kind.USER_DELETE : Kind.DISCIPLINE_DELETE,
                Status.PENDING
        );
        long updateCount = approvalRepository.countByKindAndStatus(
                employee.getRole() == UserRole.DEAN ?
                Kind.USER_UPDATE : Kind.DISCIPLINE_UPDATE,
                Status.PENDING
        );

        if (employee.getRole() == UserRole.DEAN){
            createCount += approvalRepository.countByKindAndStatus(
                Kind.AVAILABLE_DISCIPLINE_CHANGE,
                Status.PENDING
            );
        }
        return new ApprovalsCounterResponse(
                createCount + deleteCount + updateCount,
                List.of(
                        new ApprovalsCounterResponse.KindCounter(Kind.USER_CREATE.name(), createCount),
                        new ApprovalsCounterResponse.KindCounter(Kind.USER_DELETE.name(), deleteCount),
                        new ApprovalsCounterResponse.KindCounter(Kind.USER_UPDATE.name(), updateCount)
                )
        );
    }

    private Approval getApproval(Long id){
        return approvalRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException(
                        "Заявка по такому айди не найдена!",
                        "id",
                        "Введите другой айди"
                )
        );
    }

    @Transactional
    public int approveAll(){
        List<Approval> pendingApprovals = approvalRepository.findAllByStatus(Status.PENDING);
        pendingApprovals.forEach( approval ->{
                    approval.setStatus(Status.APPROVED);
                    approvalRepository.save(approval);
                    onApprovalDoAction(approval);
                }
        );
        return pendingApprovals.size();
    }

    private void validatePending(Approval approval){
        if (approval.getStatus() != Status.PENDING){
            throw new ValidationError(
                    "Можно изменять заявки только со статусом ожидания!",
                    "approval",
                    "Выберите другую заявку"
            );
        }
    }

    /// Хочется реализовать валидацию: нельзя подтвердить уже подтверждённую заявку, но в контракте явно не указано
    @Transactional
    public ApprovalResponse acceptApproval(Long id){
        Approval approval = getApproval(id);
        validatePending(approval);
        approval.setStatus(Status.APPROVED);
        onApprovalDoAction(approval);
        return Mapper.mapApprovalToResponse(approval);
    }

    @Transactional
    public ApprovalResponse rejectApproval(Long id){
        Approval approval = getApproval(id);
        validatePending(approval);
        approval.setStatus(Status.REJECTED);
        return Mapper.mapApprovalToResponse(approval);
    }

    @Transactional
    public void onApprovalDoAction(Approval approval){

        if (approval.getStatus() != Status.APPROVED){
            throw new IllegalArgumentException(
                    "Аргументом данного метода  может являться только подтверждённая заявка"
            );
        }

        switch (approval.getKind()){
            case USER_CREATE -> employeeService.saveEmployee(approval.getAfter());
            case USER_UPDATE -> employeeService.updateEmployee(
                    approval.getEmployee().getId(), approval.getAfter()
            );
            case USER_DELETE -> employeeService.deleteEmployee(approval.getEmployee().getId());
            case DISCIPLINE_CREATE -> disciplineService.save(
                    Mapper.mapApprovalAfterToDiscipline(approval.getAfter())
            );
            case DISCIPLINE_UPDATE -> disciplineService.update(
                    Mapper.mapApprovalAfterToDiscipline( approval.getAfter())
                    , approval.getDiscipline().getId());
            case DISCIPLINE_DELETE -> disciplineService.delete(approval.getDiscipline().getId());
            case AVAILABLE_DISCIPLINE_CHANGE -> disciplineService.saveAvailableDisciplines(approval);
        }
    }

    protected List<Approval> getMissedApprovals(){
        return approvalRepository.findAllBySent(false);
    }

    @Transactional
    protected void markAsSent(Long approvalId){
        int affectedRows = approvalRepository.updateSentTrueById(approvalId);
        if (affectedRows == 0)
            throw new UserNotFoundException(
                    "Такой заявки не существует",
                    "id",
                    "Введите другой айди"
            );
    }
}
