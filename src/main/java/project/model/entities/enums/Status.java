package project.model.entities.enums;

public enum Status implements ParseableEnum{

    ACTIVE,
    REJECTED,
    PENDING_CREATE,
    PENDING_UPDATE,
    PENDING_DELETE;

    public static Status fromString(String value){
        return ParseableEnum.fromString(
                Status.class,
                value,
                "status",
                "Такого статуса не существует",
                "Введите новый статус"
        );
    }
}
