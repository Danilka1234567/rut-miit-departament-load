package project.model.entities.enums;

public enum Statuses implements ParseableEnum{

    ACTIVE,
    REJECTED,
    PENDING_CREATE,
    PENDING_UPDATE,
    PENDING_DELETE;

    public static Statuses fromString(String value){
        return ParseableEnum.fromString(
                Statuses.class,
                value,
                "status",
                "Такого статуса не существует",
                "Введите новый статус"
        );
    }
}
