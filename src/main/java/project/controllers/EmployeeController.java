package project.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import project.model.dto.request.EmployeeRequest;
import project.model.dto.response.EmployeeResponse;
import project.model.dto.response.EmployeesPageResponse;
import project.model.entities.employees.BaseEmployee;
import project.model.entities.enums.UserRole;
import project.model.services.EmployeeApprovalService;
import project.model.services.EmployeeService;
import project.model.services.Mapper;


@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@PreAuthorize("hasRole('" + UserRole.Values.ADMIN + "')")
public class EmployeeController {

    private final EmployeeService employeeService;
    private final EmployeeApprovalService employeeApprovalService;

    @GetMapping()
    public ResponseEntity<EmployeesPageResponse> getEmployeesPage(
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(defaultValue = "0") int offset){

        Page<EmployeeResponse> employeesPage = employeeService.getEmployeesPage(limit, offset);

        EmployeesPageResponse responseBody = new EmployeesPageResponse(
                employeesPage.getContent(),
                employeesPage.getTotalElements()
        );

        return ResponseEntity.ok(responseBody);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> getEmployee(@PathVariable Long id){
        BaseEmployee employee = employeeService.getEmployee(id);
        return ResponseEntity.ok(Mapper.mapEmployeeToResponse(employee));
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
