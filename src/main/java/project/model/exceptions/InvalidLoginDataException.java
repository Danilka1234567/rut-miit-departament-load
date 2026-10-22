package project.model.exceptions;

import lombok.Getter;


@Getter
public class InvalidLoginDataException extends BaseException {
    public InvalidLoginDataException(String message, String fieldName, String fieldMessage) {
        super(message, fieldName, fieldMessage);
    }
}
