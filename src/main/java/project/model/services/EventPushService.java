package project.model.services;

import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import project.model.dto.ApprovalCreatedDto;
import project.model.dto.PendingEmployeeData;
import project.model.entities.Approval;
import project.model.repository.ApprovalRepository;

import java.io.IOException;
import java.time.Instant;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
public class EventPushService {

    private final ApprovalRepository approvalRepository;

    private final Set<SseEmitter> emitters = ConcurrentHashMap.newKeySet();

    @Transactional(readOnly = true)
    public SseEmitter connect(){
        SseEmitter emitter = new SseEmitter(30 * 60 * 1000L);
        emitters.add(emitter);

        emitter.onCompletion(
                () -> emitters.remove(emitter)
        );

        emitter.onTimeout(emitter::complete);
        emitter.onError((e) -> emitter.complete());

        replayMissedEvents(emitter);
        return emitter;
    }


    protected void replayMissedEvents(SseEmitter emitter){
        List<Approval> missed = approvalRepository.findAllBySentFalseOrderByCreatedAtAsc();
        for (Approval event : missed){
            try{
                emitter.send(SseEmitter.event()
                        .id(String.valueOf(event.getId()))
                        .name(event.getKind().name())
                        .data(ApprovalPushDto.fromEntity(event) ,MediaType.APPLICATION_JSON)
                );
                markAsSent(event.getId());

            } catch (IOException | IllegalStateException e) {
                emitter.completeWithError(e);
                break;
            }
        }
    }

    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT)
    @Async
    public void onApprovalCreated(ApprovalCreatedDto dto){
        broadcast(dto.id(), dto.kind(), dto);
    }


    protected void broadcast(Long eventId, String eventType, Object payload){

        boolean anySent = false;

        for (SseEmitter emitter : emitters){
            try{
                emitter.send(SseEmitter.event()
                        .id(String.valueOf(eventId))
                        .name(eventType)
                        .data(payload, MediaType.APPLICATION_JSON));

                anySent = true;

            } catch (IOException | IllegalStateException e) {
                emitters.remove(emitter);
            }
        }

        if (anySent)
            markAsSent(eventId);
    }


    protected void markAsSent(Long approvalId){
        approvalRepository.updateSentTrueById(approvalId);
    }

    @Scheduled(fixedRate = 15000)
    public void heartBeat(){
        for (SseEmitter emitter : emitters){
            try{
                emitter.send(SseEmitter.event().comment("ping"));
            }catch (IOException | IllegalStateException e){
                emitters.remove(emitter);
            }
        }
    }

    public record ApprovalPushDto(
            String status,
            Instant createdAt,
            PendingEmployeeData employeeData,
            PendingEmployeeData before,
            PendingEmployeeData after
    ){
        private static ApprovalPushDto fromEntity(Approval approval){
            return new ApprovalPushDto(
                    approval.getStatus().name(),
                    approval.getCreatedAt(),
                    approval.getEmployee() != null ? PendingEmployeeData.fromEmployee(approval.getEmployee()) : null,
                    approval.getBefore(),
                    approval.getAfter()
            );
        }
    }
}
