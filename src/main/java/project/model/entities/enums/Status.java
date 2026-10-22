package project.model.entities.enums;

public enum Status implements ParseableEnum{

    APPROVED,
    REJECTED,
    PENDING;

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
