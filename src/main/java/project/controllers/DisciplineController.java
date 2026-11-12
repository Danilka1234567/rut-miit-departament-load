package project.controllers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import project.model.dto.request.DisciplineChangeRequest;
import project.model.dto.request.DisciplineRequest;
import project.model.dto.response.DisciplineResponse;
import project.model.entities.Discipline;
import project.model.entities.enums.UserRole;
import project.model.services.DisciplineApprovalService;
import project.model.services.DisciplineService;
import project.model.services.Mapper;

import java.util.List;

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
    public ResponseEntity<List<DisciplineResponse>> getAllDisciplines(){
        log.info("Дёрнули ручку api/v1/disciplines");
        List<DisciplineResponse> responseBody = disciplineService.getAllDisciplines().stream()
                .map(discipline -> new DisciplineResponse(
                        discipline.getId(),
                        discipline.getName(),
                        discipline.getTotalHours(),
                        discipline.getTeacher() != null
                )).toList();
        return ResponseEntity.ok(responseBody);
    }

    @PostMapping()
    public ResponseEntity<Void> addDiscipline(@RequestBody DisciplineRequest request){
        disciplineService.save(Mapper.mapRequestToDiscipline(request));
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> changeDiscipline(@RequestBody DisciplineRequest request, @PathVariable Long id){
        Discipline discipline = Mapper.mapRequestToDiscipline(request);
        disciplineService.update(discipline, id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDiscipline(@PathVariable Long id){
        disciplineService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
