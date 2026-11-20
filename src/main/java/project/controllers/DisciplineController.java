package project.controllers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import project.model.dto.request.DisciplineChangeRequest;
import project.model.dto.request.DisciplineRequest;
import project.model.dto.response.DisciplinePageResponse;
import project.model.entities.enums.UserRole;
import project.model.services.DisciplineApprovalService;
import project.model.services.DisciplineService;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/disciplines")
@PreAuthorize(DisciplineController.HAS_UMR_ROLE)
public class DisciplineController {

    private final DisciplineService disciplineService;
    private final DisciplineApprovalService disciplineApprovalService;

    public static final String HAS_UMR_ROLE = "hasRole('" + UserRole.Values.UMR + "')";
    public static final String HAS_DEAN_ROLE = "hasRole('" + UserRole.Values.DEAN + "')";

    @PostMapping("change-requests")
    @PreAuthorize(HAS_DEAN_ROLE)
    public ResponseEntity<Void> sendDisciplineUpdateApproval(@RequestBody DisciplineChangeRequest request){
        System.out.println("Вызвали change-requests!");
        disciplineApprovalService.formDisciplineApproval(request);
        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }

    @GetMapping()
    public ResponseEntity<DisciplinePageResponse> getAllDisciplines(
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(defaultValue = "0") int offset,
            @RequestParam(required = false) String query
    ){
        log.info("Дёрнули ручку api/v1/disciplines");
        DisciplinePageResponse responseBody =
                disciplineService.getAllDisciplines(query, limit, offset);
        return ResponseEntity.ok(responseBody);
    }

    @PostMapping()
    public ResponseEntity<Void> addDiscipline(@RequestBody DisciplineRequest request){
        disciplineService.save(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> changeDiscipline(@RequestBody DisciplineRequest request, @PathVariable Long id){
        disciplineService.update(request, id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDiscipline(@PathVariable Long id){
        disciplineService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
