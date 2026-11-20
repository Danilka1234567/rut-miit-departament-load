package project.model.entities;

import project.model.vo.Semester;

public record AvailableDisciplineData(
        Long disciplineId,
        String name,
        Semester semester
){ }
