package project.model.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import project.model.entities.Discipline;

@Getter
@AllArgsConstructor
public class SubjectRequest {
    private final EmployeeRequest employee;
    private final Discipline discipline;
}
