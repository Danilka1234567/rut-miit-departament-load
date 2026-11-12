package project.model.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.model.dto.request.DisciplineChangeRequest;
import project.model.dto.request.DisciplineRequest;
import project.model.entities.Approval;
import project.model.entities.ApprovalData;
import project.model.entities.Discipline;
import project.model.entities.enums.Kind;
import project.model.entities.enums.Status;
import project.model.exceptions.ValidationError;
import project.model.vo.Semester;

@RequiredArgsConstructor
@Service
public class DisciplineApprovalService {

    private final ApprovalService approvalService;
    private final DisciplineService disciplineService;


    public void formDisciplineApproval(DisciplineChangeRequest request){
        switch (Kind.fromString(request.action().toUpperCase().trim())){
            case DISCIPLINE_CREATE -> formDisciplineCreationApproval(request.data());
            case DISCIPLINE_UPDATE -> formDisciplineUpdationApproval(request.disciplineId(), request.data());
            case DISCIPLINE_DELETE -> formDisciplineDeletionApproval(request.disciplineId());
        }
    }

    @Transactional
    protected void formDisciplineCreationApproval(DisciplineRequest data){
        Approval approval = new Approval(
                Kind.DISCIPLINE_CREATE,
                Status.PENDING,
                null,
                null,
                null,
                ApprovalData.disciplineData(
                        data.getName(),
                        data.getHours().lecture(),
                        data.getHours().practice(),
                        data.getHours().lab(),
                        false,
                        new Semester(data.getSemester())
                )
        );

        approvalService.saveAndPublishEvent(approval);
    }

    private void validateId(Long id){
        if (id == null)
            throw new ValidationError(
                    "Нельзя изменить/удалить несуществующую дисциплину!",
                    "disciplineId",
                    "Введите другой индетификационный номер"
            );
    }

    @Transactional
    protected void formDisciplineUpdationApproval(Long disciplineId, DisciplineRequest after){
        validateId(disciplineId);

        Discipline discipline = disciplineService.getDiscipline(disciplineId);

        Approval approval = new Approval(
                Kind.DISCIPLINE_UPDATE,
                Status.PENDING,
                discipline,
                null,
                ApprovalData.disciplineData(
                        discipline.getName(),
                        discipline.getLectureHours(),
                        discipline.getPracticeHours(),
                        discipline.getLabHours(),
                        discipline.getTeacher() != null,
                                discipline.getSemester()
                ),
                ApprovalData.disciplineData(
                        after.getName(),
                        after.getHours().lecture(),
                        after.getHours().practice(),
                        after.getHours().lab(),
                        discipline.getTeacher() != null,
                        discipline.getSemester()
                )
        );

        approvalService.saveAndPublishEvent(approval);
    }

    @Transactional
    protected void formDisciplineDeletionApproval(Long disciplineId){
        validateId(disciplineId);

        Discipline discipline = disciplineService.getDiscipline(disciplineId);

        Approval approval = new Approval(
                Kind.DISCIPLINE_DELETE,
                Status.PENDING,
                discipline,
                null,
                ApprovalData.disciplineData(
                        discipline.getName(),
                        discipline.getLectureHours(),
                        discipline.getPracticeHours(),
                        discipline.getLabHours(),
                        discipline.getTeacher() != null,
                        discipline.getSemester()
                ),
                null
        );

        approvalService.saveAndPublishEvent(approval);
    }
}
