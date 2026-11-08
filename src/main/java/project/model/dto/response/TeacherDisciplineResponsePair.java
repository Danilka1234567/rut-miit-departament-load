package project.model.dto.response;

public record TeacherDisciplineResponsePair(
        DisciplineResponse discipline,
        TeacherResponse teacher
) {
}