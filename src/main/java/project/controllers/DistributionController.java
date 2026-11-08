package project.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import project.model.dto.response.TeacherDisciplineResponsePair;
import project.model.entities.enums.UserRole;
import project.model.services.DisciplineService;
import project.model.vo.Semester;

import java.util.List;

@RestController
@RequestMapping("api/v1/distribution")
@RequiredArgsConstructor
@PreAuthorize("hasRole('" + UserRole.Values.UMR +"')")
public class DistributionController {

    private final DisciplineService disciplineService;

    @GetMapping()
    public ResponseEntity<List<TeacherDisciplineResponsePair>> getDistribution(@RequestParam String semester){
        List<TeacherDisciplineResponsePair> responseBody = disciplineService.getAssignedDisciplines(new Semester(semester));
        return ResponseEntity.ok(responseBody);
    }

}
