package project.model.exceptions;

public class ValidationError extends BaseException {
    public ValidationError(String message, String fieldName, String fieldMessage) {
        super(message, fieldName, fieldMessage);
    }
}
