package project.model.exceptions;

import lombok.Getter;

import java.util.Map;

@Getter
public class InvalidLoginDataException extends BaseException {
    public InvalidLoginDataException(String message, String fieldName, String fieldMessage) {
        super(message, fieldName, fieldMessage);
    }
}
