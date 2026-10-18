package project.model.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
public class DisciplineRequest {
    private final String name;
    private final int semester;
    private final Hours hours;

    public DisciplineRequest(String name, int semester, int lectureHours, int practiceHours,
                             int labHours) {
        this.name = name;
        this.semester = semester;
        this.hours = new Hours(
                lectureHours,
                practiceHours,
                labHours,
                lectureHours + practiceHours + labHours
        );
    }

    @Getter
    @AllArgsConstructor
    private static class Hours{
        private final int lecture;
        private final int practice;
        private final int lab;
        private final int total;
    }
}
