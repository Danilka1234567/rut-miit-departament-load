package project.model.dto.response;

public record DisciplineResponse (
        Long id,
        String name,
        Boolean selected,
        Boolean pending
){
}
