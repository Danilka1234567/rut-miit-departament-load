package project.controllers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import project.model.dto.request.ApprovalsPageRequest;
import project.model.dto.response.ApprovalsPageResponse;
import project.model.dto.response.ApprovalResponse;
import project.model.dto.response.ApprovalsCounterResponse;
import project.model.dto.response.ApproveAllResponse;
import project.model.entities.enums.Kind;
import project.model.entities.enums.Status;
import project.model.entities.enums.UserRole;
import project.model.services.ApprovalService;
import project.model.services.EventPushService;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/approvals")
@PreAuthorize("hasAnyRole('DEAN', 'UMR')")
public class ApprovalController {

    private final EventPushService pushService;
    private final ApprovalService approvalService;

    @GetMapping
    public ResponseEntity<ApprovalsPageResponse> getApprovalsPage(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(defaultValue = "0") int offset,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String kind
    ){
        ApprovalsPageResponse responseBody = approvalService.getApprovalsPage(
                status != null ? Status.fromString(status) : null,
                kind != null ? Kind.fromString(kind) : null,
                limit,
                offset,
                userDetails.getAuthorities()
        );
        return ResponseEntity.ok(responseBody);
    }

    /// Проверка роли отключена для тестирования
    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter streamApprovals(@RequestParam String role){
        return pushService.connect(
                UserRole.fromString(role)
        );
    }

    @GetMapping("/count")
    public ResponseEntity<ApprovalsCounterResponse> getApprovalsCount(@AuthenticationPrincipal UserDetails userDetails){
        log.info("called api/v1/approvals/count");
        ApprovalsCounterResponse responseBody = approvalService.getApprovalsCount(userDetails);
        return ResponseEntity.ok(responseBody);
    }

    @PostMapping("/{id}/approve")
    public ResponseEntity<ApprovalResponse> approve(@PathVariable Long id){
        System.out.println("Вызывали approve!");
        ApprovalResponse responseBody = approvalService.acceptApproval(id);
        return ResponseEntity.ok(responseBody);
    }

    @PostMapping("/{id}/reject")
    public ResponseEntity<ApprovalResponse> reject(@PathVariable Long id){
        ApprovalResponse responseBody = approvalService.rejectApproval(id);
        return ResponseEntity.ok(responseBody);
    }

    @PostMapping("/approve-all")
    public ResponseEntity<ApproveAllResponse> approveAll(){
        int approvedCount = approvalService.approveAll();
        ApproveAllResponse responseBody = new ApproveAllResponse(approvedCount);
        return ResponseEntity.ok(responseBody);
    }
}
