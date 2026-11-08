package project.model.dto.request;

import java.util.List;

public record DistributionRequest(
    int semester,
    List<DisciplineIdAndTeacherId> items
) {

    public record DisciplineIdAndTeacherId(
            Long disciplineId,
            Long teacherId
    ){}
}
