package project.model.services;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.stereotype.Service;
import project.configs.jwt.JwtService;
import project.model.dto.request.LoginRequest;
import project.model.dto.response.AuthResponse;
import project.model.dto.response.EmployeeResponse;
import project.model.entities.employees.BaseEmployee;
import project.model.exceptions.InvalidLoginDataException;
import project.model.exceptions.UserNotFoundException;
import project.model.repository.EmployeeRepository;
import project.model.vo.Email;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final EmployeeRepository employeeRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request){

        BaseEmployee employee = employeeRepository.findByEmail(new Email(request.getEmail()))
                .orElseThrow(() -> new UserNotFoundException(
                        "Пользователя с таким email не существует",
                        "email",
                        "Укажите другую почту"
                ));

        try{
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );
        }catch (AuthenticationException e){
            throw new InvalidLoginDataException(
                    "Неверный пароль или почта!",
                    "email or password",
                    "Укажите новые данные для входа"
            );
        }

        String jwtToken = jwtService.generateToken(employee);
        Instant expiresAt = jwtService.extractExpiration(jwtToken);
        EmployeeResponse response = Mapper.mapEmployeeToResponse(employee);

        return new AuthResponse(jwtToken, expiresAt, response);
    }

    @Transactional(readOnly = true)
    public EmployeeResponse getCurrentUser(UserDetails userDetails){
        BaseEmployee employee = employeeRepository.findByEmail(new Email(userDetails.getUsername()))
                .orElseThrow(() -> new UserNotFoundException(
                        "Пользователь с таким email не существует!",
                        "email",
                        "Введите другой email"
                ));
        return Mapper.mapEmployeeToResponse(employee);
    }
}
