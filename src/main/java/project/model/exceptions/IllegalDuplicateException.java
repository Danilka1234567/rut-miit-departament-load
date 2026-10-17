package project.model.exceptions;

public class IllegalDuplicateException extends BaseException {
    public IllegalDuplicateException(String message, String fieldName, String fieldMessage) {
        super(message, fieldName, fieldMessage);
    }
}
