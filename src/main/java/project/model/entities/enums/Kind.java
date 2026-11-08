package project.model.entities.enums;

public enum Kind implements ParseableEnum{

    USER_CREATE,
    USER_UPDATE,
    USER_DELETE,
    DISCIPLINE_UPDATE,
    DISCIPLINE_CREATE,
    DISCIPLINE_DELETE;

    public static Kind fromString(String value){
        return ParseableEnum.fromString(
                Kind.class,
                value,
                "Тип заявки",
                "Неизвестный тип заявки",
                "Введите другой тип заявки"
        );
    }
}
