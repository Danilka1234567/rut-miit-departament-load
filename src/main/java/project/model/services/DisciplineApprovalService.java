package project.model.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.model.dto.request.DisciplineChangeRequest;
import project.model.dto.request.DisciplineRequest;
import project.model.entities.Approval;
import project.model.entities.Discipline;
import project.model.entities.enums.Kind;
import project.model.exceptions.ValidationError;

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
    protected void formDisciplineCreationApproval(DisciplineRequest request){
        Approval approval = Mapper.mapDisciplineToApproval(request);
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
        Approval approval = Mapper.mapDisciplineToApproval(after, discipline);
        approvalService.saveAndPublishEvent(approval);
    }

    @Transactional
    protected void formDisciplineDeletionApproval(Long disciplineId){
        validateId(disciplineId);
        Discipline discipline = disciplineService.getDiscipline(disciplineId);
        Approval approval = Mapper.mapDisciplineToApproval(discipline);
        approvalService.saveAndPublishEvent(approval);
    }
}
