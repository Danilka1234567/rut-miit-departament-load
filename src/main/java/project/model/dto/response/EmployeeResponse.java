package project.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class EmployeeResponse {

    private Long id;
    private String fullName;
    private String position;
    private String email;
    private String phone;
    private String role;
    private String status;


}
