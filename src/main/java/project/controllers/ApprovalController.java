package project.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import project.model.services.EventPushService;

import java.awt.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/notification")
public class ApprovalController {

    private final EventPushService pushService;

    /// Проверка роли отключена для тестирования
    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    ///@PreAuthorize("hasRole('" + UserRole.Values.DEAN + "')")
    public SseEmitter streamApprovals(){
        return pushService.connect();
    }


}
