package project.model.dto.request;

import project.model.dto.Hours;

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
}
