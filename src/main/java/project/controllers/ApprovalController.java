package project.controllers;

import lombok.RequiredArgsConstructor;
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

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/approvals")
@PreAuthorize("hasAnyRole('DEAN', 'UMR')")
public class ApprovalController {

    private final EventPushService pushService;
    private final ApprovalService approvalService;

    @GetMapping
    public ResponseEntity<ApprovalsPageResponse> getApprovalsPage(@AuthenticationPrincipal UserDetails userDetails, @ParameterObject ApprovalsPageRequest request){
        Page<ApprovalResponse> approvalResponsePage = approvalService.getApprovalsPage(
                Status.PENDING,
                request.kind() != null ? Kind.fromString(request.kind()) : null,
                request.limit(),
                request.offset(),
                userDetails.getAuthorities()
        );

        List<ApprovalResponse> items = new ArrayList<>();
        approvalResponsePage.forEach(items::add);

        ApprovalsPageResponse responseBody = new ApprovalsPageResponse(
                items,
                items.size()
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
    public ResponseEntity<ApprovalsCounterResponse> getApprovalsCount(){
        ApprovalsCounterResponse responseBody = approvalService.getApprovalsCount();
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
