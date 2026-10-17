package project.model.exceptions;

import lombok.Getter;

import java.util.HashMap;

@Getter
public class NotAllowedException extends BaseException {

    private final String action;

    public NotAllowedException(String message, String fieldName, String fieldMessage, String action) {
        super(message, fieldName, fieldMessage);
        this.action = action;
    }
}
