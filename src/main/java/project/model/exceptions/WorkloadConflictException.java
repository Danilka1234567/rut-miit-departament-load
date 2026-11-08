package project.model.exceptions;

public class WorkloadConflictException extends BaseException {

    public WorkloadConflictException(String message, String fieldName, String fieldMessage) {
        super(message, fieldName, fieldMessage);
    }
}
