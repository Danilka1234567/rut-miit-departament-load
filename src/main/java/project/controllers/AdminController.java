package project.controllers;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import project.model.dto.request.EmployeeRequest;
import project.model.dto.response.EmployeeResponse;
import project.model.services.AdminService;


@RestController
@RequestMapping("/api/v1/users")
@AllArgsConstructor
public class AdminController {

    private final AdminService adminService;

//    @GetMapping("/users")
//    public ResponseEntity<EmployeePageResponse> getEmployeesPage(@RequestBody Pageable pageable,
//                                                                 @RequestBody Statuses status){
//
//    }

    @PostMapping()
    public HttpStatus registerNewEmployee(@RequestBody EmployeeRequest request){
        adminService.register(request);
        return HttpStatus.valueOf(202);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> getEmployee(@PathVariable Long id){
        EmployeeResponse responseBody = adminService.getEmployeeById(id);
        return ResponseEntity.ok(responseBody);
    }

    @PatchMapping("/{id}")
    public HttpStatus updateEmployeeInfo(@PathVariable Long id, @RequestBody EmployeeRequest employeeRequest){
        adminService.updateEmployeeInfo(employeeRequest, id);
        return HttpStatus.valueOf(202);
    }

    @DeleteMapping("/{id}")
    public HttpStatus deleteEmployee(@PathVariable Long id){
        adminService.deleteEmployee(id);
        return HttpStatus.valueOf(202);
    }
}
