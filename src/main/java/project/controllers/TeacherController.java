package project.controllers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import project.model.dto.request.EmployeeRequest;
import project.model.dto.response.TeacherDisciplineResponse;
import project.model.dto.response.TeacherResponse;
import project.model.dto.response.TeacherWorkloadResponse;
import project.model.dto.response.WorkLoadResponse;
import project.model.entities.enums.UserRole;
import project.model.services.EmployeeApprovalService;
import project.model.services.EmployeeService;
import project.model.services.TeacherService;
import project.model.vo.Semester;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("api/v1/teachers")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;
    private final EmployeeApprovalService employeeApprovalService;

    private final static String HAS_TEACHER_ROLE = "hasRole('" + UserRole.Values.TEACHER + "')";
    private final static String HAS_UMR_ROLE = "hasRole('" + UserRole.Values.UMR + "')";

    @GetMapping("/me")
    @PreAuthorize(HAS_TEACHER_ROLE)
    public ResponseEntity<WorkLoadResponse> getWorkload(@AuthenticationPrincipal UserDetails userDetails,
                                                        @RequestParam String semester){
        log.info("GET api/v1/teachers/me");
        WorkLoadResponse responseBody = teacherService.getWorkload(userDetails, new Semester(semester));
        return ResponseEntity.ok(responseBody);
    }

    @PutMapping
    @PreAuthorize(HAS_UMR_ROLE)
    public ResponseEntity<Void> registerNewTeacher(@RequestBody EmployeeRequest request){
        log.info("PUT api/v1/teachers");
        teacherService.saveTeacher(request);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PatchMapping("/{id}")
    @PreAuthorize(HAS_UMR_ROLE)
    public ResponseEntity<Void> updateTeacher(@PathVariable Long id, @RequestBody EmployeeRequest request){
        log.info("PATCH api/v1/teachers/{id}");
        teacherService.updateTeacher(request, id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("/{id}")
    @PreAuthorize(HAS_UMR_ROLE)
    public ResponseEntity<Void> deleteTeacher(@PathVariable Long id){
        log.info("DELETE api/v1/teachers/{id}");
        teacherService.deleteTeacher(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping("/me/disciplines")
    @PreAuthorize(HAS_TEACHER_ROLE)
    public ResponseEntity<List<TeacherDisciplineResponse>> getDisciplines(@AuthenticationPrincipal UserDetails userDetails){
        log.info("GET api/v1/teachers/me/disciplines");
        List<TeacherDisciplineResponse> responseBody = teacherService.getAllDisciplines(userDetails);
        return ResponseEntity.ok(responseBody);
    }

    @PutMapping("me/disciplines")
    @PreAuthorize(HAS_TEACHER_ROLE)
    public ResponseEntity<Void> saveDisciplines(@AuthenticationPrincipal UserDetails userDetails,
                                      @RequestBody List<Long> disciplineIds){
        log.info("PUT ручку api/v1/teachers/me/disciplines");
        teacherService.sendAvailableDisciplinesChangeApproval(disciplineIds, userDetails);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping
    @PreAuthorize(HAS_UMR_ROLE)
    public ResponseEntity<List<TeacherWorkloadResponse>> getAllWorkloads(){
        System.out.println("Дёрнули getAllWorkloads!");
        List<TeacherWorkloadResponse> responseBody = teacherService.getAllWorkloads();
        return ResponseEntity.ok(responseBody);
    }

    @PostMapping("/{id}/discipline-assignments/validate")
    @PreAuthorize(HAS_UMR_ROLE)
    public ResponseEntity<Void> validateWorkload(@PathVariable Long id,
                                       @RequestBody List<Long> disciplineIds){
        StringBuilder ids = new StringBuilder();
        ids.append("{");
        disciplineIds.forEach(discplineId -> {
                    ids.append(discplineId);
                    ids.append(", ");
                }
        );
        ids.append("}");

        log.info(
                "дёрнули ручку api/v1/teachers/{id}/discipline-assignments/validate, значение ids: " + ids
        );
        teacherService.validateAssignableDisciplines(id, disciplineIds);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PutMapping("/{id}/discipline-assignments")
    @PreAuthorize(HAS_UMR_ROLE)
    public ResponseEntity<Void> saveWorkload(@PathVariable Long id,
                                   @RequestBody List<Long> disciplineIds){
        StringBuilder ids = new StringBuilder();
        ids.append("{");
        disciplineIds.forEach(discplineId -> {
                    ids.append(discplineId);
                    ids.append(", ");
                }
            );
        ids.append("}");

        log.info("дёрнули ручку api/v1/teachers/{id}/discipline-assignments, значение ids: " + ids);
        teacherService.changeAssignedDisciplines(id, disciplineIds);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping("/{id}/discipline-assignments")
    @PreAuthorize(HAS_UMR_ROLE)
    public ResponseEntity<TeacherWorkloadResponse> getWorkload(@PathVariable Long id){
        System.out.println("Вызвали discipline-assignments!");
        TeacherWorkloadResponse responseBody = teacherService.getWorkload(id);
        return ResponseEntity.ok(responseBody);
    }

    @GetMapping(params = "assignableTo")
    @PreAuthorize(HAS_UMR_ROLE)
    public ResponseEntity<List<TeacherResponse>> getAssignableTeachers(@RequestParam("assignableTo") Long disciplineId){
        List<TeacherResponse> responseBody = teacherService.getAssignableTeachers(disciplineId).stream()
                .map(teacher ->
                        new TeacherResponse(
                                teacher.getId(),
                                teacher.getFullName(),
                                teacher.getPosition().name()
                        )
                ).toList();
        return ResponseEntity.ok(responseBody);
    }
}
