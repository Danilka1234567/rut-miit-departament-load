package project.model.exceptions;

public class HasPendingRequestException extends BaseException {
    public HasPendingRequestException(String message, String fieldName, String fieldMessage) {
        super(message, fieldName, fieldMessage);
    }
}
