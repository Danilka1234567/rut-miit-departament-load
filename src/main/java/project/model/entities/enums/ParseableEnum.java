package project.model.entities.enums;

import project.model.exceptions.ValidationError;

public interface ParseableEnum {

    static <E extends Enum<E> & ParseableEnum> E fromString(
            Class<E> enumClass,
            String value,
            String fieldName,
            String errorMessage,
            String fieldMessage
    ) {
        try{
            return Enum.valueOf(enumClass, value);
        }catch (IllegalArgumentException e){
            throw new ValidationError(
                    errorMessage,
                    fieldName,
                    fieldMessage
            );
        }
    }

}
