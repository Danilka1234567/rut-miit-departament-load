package project.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import project.model.dto.response.DisciplineResponse;
import project.model.dto.response.WorkLoadResponse;
import project.model.services.TeacherService;

import java.util.List;

@RestController
@RequestMapping("api/v1/teachers/me")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;

    @GetMapping
    public ResponseEntity<WorkLoadResponse> getWorkload(@AuthenticationPrincipal UserDetails userDetails,
                                                        @RequestParam int semester){
        WorkLoadResponse responseBody = teacherService.getWorkload(userDetails, semester);
        return ResponseEntity.ok(responseBody);
    }

    @GetMapping("/disciplines")
    public ResponseEntity<List<DisciplineResponse>> getDisciplines(@AuthenticationPrincipal UserDetails userDetails){
        List<DisciplineResponse> responseBody = teacherService.getDisciplines(userDetails);
        return ResponseEntity.ok(responseBody);
    }

    @PutMapping("/disciplines")
    public HttpStatus saveDisciplines(@AuthenticationPrincipal UserDetails userDetails,
                                      @RequestBody List<Long> disciplineIds){
        teacherService.saveDisciplines(userDetails, disciplineIds);
        return HttpStatus.OK;
    }
}
