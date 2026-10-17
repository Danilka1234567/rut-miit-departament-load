package project.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@AllArgsConstructor
@Getter
public class AuthResponse {

    private final String token;
    private final Instant expiresAt;
    private final EmployeeResponse response;

}
