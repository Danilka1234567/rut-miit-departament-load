package project.model.exceptions;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

@Getter
public  abstract class BaseException extends RuntimeException {

    protected final Map<String, String> fields = new HashMap<>();

    public BaseException(String message, String fieldName, String fieldMessage) {
        super(message);
        fields.put("field", fieldName);
        fields.put("message", fieldMessage);
    }

}
