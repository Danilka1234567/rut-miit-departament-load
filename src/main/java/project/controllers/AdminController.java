package project.controllers;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import project.model.dto.request.EmployeeRequest;
import project.model.dto.response.EmployeeResponse;
import project.model.dto.response.EmployeeSearchResponse;
import project.model.entities.enums.Statuses;
import project.model.services.AdminService;


@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/users")
    public ResponseEntity<EmployeeSearchResponse> getEmployeesPage(
            @RequestParam(required = false, defaultValue = "") String q,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(defaultValue = "0") int offset){

        Statuses statusEnum = status != null ? Statuses.fromString(status) : null;

        int safeLimit = Math.max(1, limit);
        int safeOffset = Math.max(0 ,offset);

        int page =  safeOffset / safeLimit ;
        Pageable pageable = PageRequest.of(page, safeLimit);

        Page<EmployeeResponse> employeesPage = adminService.getEmployeesPage(pageable, statusEnum);

        EmployeeSearchResponse responseBody = new EmployeeSearchResponse(
                employeesPage.getContent(),
                employeesPage.getTotalElements()
        );

        return ResponseEntity.ok(responseBody);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> getEmployee(@PathVariable Long id){
        EmployeeResponse responseBody = adminService.getEmployeeById(id);
        return ResponseEntity.ok(responseBody);
    }


    @PostMapping()
    public HttpStatus registerNewEmployee(@RequestBody EmployeeRequest request){
        adminService.register(request);
        return HttpStatus.ACCEPTED;
    }


    @PatchMapping("/{id}")
    public HttpStatus updateEmployeeInfo(@PathVariable Long id, @RequestBody EmployeeRequest employeeRequest){
        adminService.updateEmployeeInfo(employeeRequest, id);
        return HttpStatus.ACCEPTED;
    }

    @DeleteMapping("/{id}")
    public HttpStatus deleteEmployee(@PathVariable Long id){
        adminService.deleteEmployee(id);
        return HttpStatus.ACCEPTED;
    }
}
