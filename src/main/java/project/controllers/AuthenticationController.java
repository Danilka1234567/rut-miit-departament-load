package project.controllers;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import project.model.dto.request.LoginRequest;
import project.model.dto.response.AuthResponse;
import project.model.dto.response.EmployeeResponse;
import project.model.services.AuthService;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request){
        AuthResponse responseBody = authService.login(request);
        return ResponseEntity.ok(responseBody);
    }

//    @PostMapping("/register")
//    public ResponseEntity<RegisterResponse> register(@RequestBody RegisterRequest request){
//        RegisterResponse responseBody = authService.register(request);
//        return new ResponseEntity<>(responseBody, HttpStatus.CREATED);
//    }

    @GetMapping("/me")
    public ResponseEntity<EmployeeResponse> getCurrentUser(@AuthenticationPrincipal
                                                            UserDetails userDetails){
        EmployeeResponse responseBody = authService.getCurrentUser(userDetails);
        return ResponseEntity.ok(responseBody);
    }

}
