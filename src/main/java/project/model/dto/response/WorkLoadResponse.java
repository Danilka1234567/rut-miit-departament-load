package project.model.dto.response;

import project.model.dto.Hours;

import java.util.List;

public record WorkLoadResponse(
    int semester,
    int totalHours,
    int disciplinesCount,
    long groupsCount,
    List<Dto> items
) {

    public static record Dto(
            DisciplineResponse discipline,
            List<String> groups,
            Hours hours
    ){
    }
}

