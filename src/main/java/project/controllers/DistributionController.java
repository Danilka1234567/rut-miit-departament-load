package project.controllers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import project.model.dto.response.TeacherDisciplineResponsePair;
import project.model.entities.enums.UserRole;
import project.model.services.DisciplineService;
import project.model.vo.Semester;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("api/v1/distribution")
@RequiredArgsConstructor
@PreAuthorize("hasRole('" + UserRole.Values.UMR +"')")
public class DistributionController {

    private final DisciplineService disciplineService;

    @GetMapping()
    public ResponseEntity<List<TeacherDisciplineResponsePair>> getDistribution(@RequestParam String semester){
        log.info("Дёрнули ручку api/v1/distribution");
        List<TeacherDisciplineResponsePair> responseBody = disciplineService.getAssignedDisciplines(new Semester(semester));
        return ResponseEntity.ok(responseBody);
    }

}
