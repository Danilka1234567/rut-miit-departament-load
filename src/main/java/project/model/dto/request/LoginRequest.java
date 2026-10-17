package project.model.dto.request;


import lombok.Getter;

@Getter
public class LoginRequest {

    private final String password;
    private final String email;

    public LoginRequest(String password, String email) {
        this.password = password;
        this.email = email;
    }
}
