package project.controllers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import project.model.dto.request.EmployeeRequest;
import project.model.dto.response.EmployeeResponse;
import project.model.dto.response.EmployeesPageResponse;
import project.model.entities.enums.UserRole;
import project.model.services.EmployeeApprovalService;
import project.model.services.EmployeeService;


@Slf4j
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@PreAuthorize("hasRole('" + UserRole.Values.ADMIN + "')")
public class EmployeeController {

    private final EmployeeService employeeService;
    private final EmployeeApprovalService employeeApprovalService;

    @GetMapping()
    @PreAuthorize("hasAnyRole('" + UserRole.Values.ADMIN + "','" + UserRole.Values.UMR + "')")
    public ResponseEntity<EmployeesPageResponse> getEmployeesPage(
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(defaultValue = "0") int offset,
            @RequestParam(required = false) String query,
            @RequestParam(required = false) String role){

        EmployeesPageResponse responseBody = employeeService.getEmployeesPage(
                query, limit, offset, role != null ? UserRole.fromString(role) : null
        );
        log.info("GET api/v1/users , responseBody length: " + responseBody.employees().size());
        return ResponseEntity.ok(responseBody);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> getEmployee(@PathVariable Long id){
        EmployeeResponse employee = employeeService.getEmployeeResponse(id);
        return ResponseEntity.ok(employee);
    }


    @PostMapping()
    public ResponseEntity<Void> registerNewEmployee(@RequestBody EmployeeRequest request){
        employeeApprovalService.formEmployeeCreationApproval(request);
        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }


    @PatchMapping("/{id}")
    public ResponseEntity<Void> updateEmployeeInfo(@PathVariable Long id, @RequestBody EmployeeRequest employeeRequest){
        employeeApprovalService.formEmployeeUpdationApproval(employeeRequest, id);
        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id){
        employeeApprovalService.formEmployeeDeletionApproval(id);
        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }
}
