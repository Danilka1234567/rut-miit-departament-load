package project.model.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import project.model.dto.response.ApprovalResponse;
import project.model.entities.Approval;
import project.model.entities.enums.Kind;
import project.model.entities.enums.UserRole;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Service
@RequiredArgsConstructor
public class EventPushService {

    private final Map<UserRole, Set<SseEmitter>> roleSetMap = new ConcurrentHashMap<>();
    private final ApprovalService approvalService;
    private final static long SSE_TIMEOUT = 10 * 60 * 1000L;

    private void removeEmitter(UserRole role, SseEmitter emitter){
        Set<SseEmitter> emitters = roleSetMap.get(role);
        if (emitters == null || emitters.isEmpty()){
            return;
        }

        emitters.remove(emitter);
        log.debug("Removed SSE emitter for role {}", role);
    }

    public SseEmitter connect(UserRole role){
        SseEmitter emitter = new SseEmitter(30 * 60 * 1000L);

        Set<SseEmitter> emitters = roleSetMap.computeIfAbsent(
                role, k -> ConcurrentHashMap.newKeySet()
        );
        emitters.add(emitter);
        log.info("New SSE connection established for role: {}. Total connections for that role: {}",
                role,
                emitters.size()
        );

        emitter.onCompletion(() ->
            removeEmitter(role, emitter)
        );

        emitter.onTimeout(() -> {
            log.warn("SSE timeout for role {}", role);
            emitter.complete();
            removeEmitter(role, emitter);
        });

        emitter.onError((e) -> {
                    log.error("SSE error for role: {}: {}", role, e.getMessage());
                    emitter.complete();
                    removeEmitter(role, emitter);
                }
        );

        return emitter;
    }


    private boolean sendEvent(SseEmitter emitter, ApprovalResponse responseBody){
        try{
            emitter.send(responseBody, MediaType.APPLICATION_JSON);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    @Transactional
    protected void replayMissedEvents(SseEmitter emitter, UserRole role){
        List<Kind> availableApprovalsKind = role.getAvailableApprovalKinds();
        List<Approval> missedApprovals = approvalService.getMissedApprovals();

        for (Approval approval : missedApprovals){
            Kind approvalKind = approval.getKind();

            if (! availableApprovalsKind.contains(approvalKind)){
                continue;
            }

            if (sendEvent(emitter, Mapper.mapApprovalToResponse(approval)))
                approvalService.markAsSent(approval.getId());
        }
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    protected void onApprovalsSave(ApprovalResponse approvalResponse){
        UserRole role = UserRole.fromKind(Kind.fromString(approvalResponse.kind()));

        boolean sent = false;
        Set<SseEmitter> emitters = roleSetMap.get(role);
        if (emitters == null){
            log.debug("No active subscribes for role: {}", role);
            return;
        }


        for (SseEmitter emitter : emitters){
            if (sendEvent(emitter, approvalResponse))
                sent = true;
        }

        if (sent)
            approvalService.markAsSent(approvalResponse.id());
    }

    @Scheduled(fixedRate = 30000)
    protected void heartBeat(){
        for (UserRole role : roleSetMap.keySet()){
            for (SseEmitter emitter : roleSetMap.get(role)){
                try{
                    emitter.send("ping");
                } catch (IOException e) {
                    log.trace("Heartbeat failed for role: {}", role);
                    removeEmitter(role, emitter);
                }
            }
        }
    }
}