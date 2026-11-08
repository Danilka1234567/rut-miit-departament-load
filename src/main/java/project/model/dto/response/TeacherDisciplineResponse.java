package project.model.dto.response;

public record TeacherDisciplineResponse(
        Long id,
        String name,
        Boolean selected,
        Boolean pending
){
}
