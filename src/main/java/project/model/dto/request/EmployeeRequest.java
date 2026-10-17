package project.model.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class EmployeeRequest {
    private final String fullName;
    private final String position;
    private final String email;
    private final String phone;
    private final String password;
    private final String role;
}
