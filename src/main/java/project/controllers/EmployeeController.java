package project.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import project.model.dto.request.EmployeeRequest;
import project.model.dto.response.EmployeeResponse;
import project.model.dto.response.EmployeeSearchResponse;
import project.model.entities.employees.BaseEmployee;
import project.model.entities.enums.Status;
import project.model.services.EmployeeApprovalService;
import project.model.services.EmployeeService;
import project.model.services.Mapper;


@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;
    private final EmployeeApprovalService employeeApprovalService;

    @GetMapping()
    public ResponseEntity<EmployeeSearchResponse> getEmployeesPage(
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(defaultValue = "0") int offset){

        Page<EmployeeResponse> employeesPage = employeeService.getEmployeesPage(limit, offset);

        EmployeeSearchResponse responseBody = new EmployeeSearchResponse(
                employeesPage.getContent(),
                employeesPage.getTotalElements()
        );

        return ResponseEntity.ok(responseBody);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> getEmployee(@PathVariable Long id){
        BaseEmployee employee = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(Mapper.mapEmployeeToResponse(employee));
    }


    @PostMapping()
    public HttpStatus registerNewEmployee(@RequestBody EmployeeRequest request){
        employeeApprovalService.sendEmployeeCreateApproval(request);
        return HttpStatus.ACCEPTED;
    }


    @PatchMapping("/{id}")
    public HttpStatus updateEmployeeInfo(@PathVariable Long id, @RequestBody EmployeeRequest employeeRequest){
        employeeApprovalService.sendUpdateEmployeeApproval(employeeRequest, id);
        return HttpStatus.ACCEPTED;
    }

    @DeleteMapping("/{id}")
    public HttpStatus deleteEmployee(@PathVariable Long id){
        employeeApprovalService.sendDeleteEmployeeApproval(id);
        return HttpStatus.ACCEPTED;
    }
}
