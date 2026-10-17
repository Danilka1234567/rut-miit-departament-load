package project.model.exceptions;

import java.util.Map;

public class UserNotFoundException extends BaseException {
    public UserNotFoundException(String message, String fieldName, String fieldMessage) {
        super(message, fieldName, fieldMessage);
    }
}
