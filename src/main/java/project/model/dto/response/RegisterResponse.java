package project.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class RegisterResponse {

    private final String message;
    private final EmployeeResponse user;

}
