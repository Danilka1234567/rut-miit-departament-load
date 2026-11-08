package project.model.dto.response;

import project.model.dto.Hours;

import java.util.List;

public record WorkLoadResponse(
    String semester,
    int totalHours,
    int disciplinesCount,
    long groupsCount,
    List<Dto> items
) {

    public record Dto(
            TeacherDisciplineResponse discipline,
            List<String> groups,
            Hours hours
    ){
    }
}

