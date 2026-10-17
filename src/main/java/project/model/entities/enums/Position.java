package project.model.entities.enums;

public enum Position implements ParseableEnum {

    ASSISTANT,
    LECTURER,
    SENIOR_LECTURER,
    ASSOCIATE_PROFESSOR,
    FULL_PROFESSOR;

    public static Position fromString(String value){
        return ParseableEnum.fromString(
                Position.class,
                value,
                "position",
                "Такой позиции не существует",
                "Введите новую позицию"
        );
    }

}
