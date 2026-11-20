package project.model.services;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.model.dto.request.GroupRequest;
import project.model.dto.response.GroupResponse;
import project.model.dto.response.GroupsPageResponse;
import project.model.entities.Discipline;
import project.model.entities.Group;
import project.model.exceptions.UserNotFoundException;
import project.model.exceptions.ValidationError;
import project.model.repository.GroupRepository;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.DoubleStream;

@Service
@RequiredArgsConstructor
public class GroupService{

    private final GroupRepository groupRepository;
    private final DisciplineService disciplineService;

    public GroupResponse getGroupResponse(Long id){
        validateIdIsNotNull(id);
        return Mapper.mapGroupToResponse(getGroup(id));
    }

    protected Group getGroup(Long id){
        return groupRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException(
                        "Такая группа не найдена!",
                        "id = " + id,
                        "Введите другой айди группы"
                )
        );
    }

    private void validateIdIsNotNull(Long id){
        if (id == null)
            throw new ValidationError(
                    "Айди не может быть пустым!",
                    "id = null",
                    "Введите действительный айди"
            );
    }

    @Transactional
    public void update(Long id, GroupRequest request){
        validateIdIsNotNull(id);
        validateExistence(id);
        Group groupFromDb = getGroup(id);

        String groupName = request.name() != null ? request.name() : groupFromDb.getName();
        int groupNumber = request.groupNumber() != null ? request.groupNumber() : groupFromDb.getGroupNumber();
        Set<Discipline> assignedDisciplines = groupFromDb.getDisciplines();

        if (request.assignedDisciplinesIds() != null)
            assignedDisciplines = new HashSet<>(disciplineService.getDisciplines(
                    request.assignedDisciplinesIds()
                )
            );

        groupFromDb.setGroupNumber(groupNumber);
        groupFromDb.setName(groupName);
        groupFromDb.setDisciplines(assignedDisciplines);
    }

    @Transactional
    public void save(GroupRequest groupRequest){
        if (100 > groupRequest.groupNumber() || groupRequest.groupNumber() > 999)
            throw new ValidationError(
                    "Номер группы - исключительно трёхзначное число!",
                    "номер группы",
                    "Введите правильный номер группы"
            );

        Set<Discipline> assignedDisciplines = null;
        if (groupRequest.assignedDisciplinesIds() != null){
            assignedDisciplines = new HashSet<>(disciplineService.getDisciplines(
                    groupRequest.assignedDisciplinesIds()
                )
            );
        }

        groupRepository.save(Mapper.mapRequestToGroup(groupRequest, assignedDisciplines));
    }

    private void validateExistence(Long id){
        if (!groupRepository.existsById(id))
            throw new UserNotFoundException(
                    "Группы с таким айди не существует!",
                    "айди группы: " + id,
                    "Ввеите правильный айди"
            );
    }

    @Transactional
    public void remove(Long id){
        validateIdIsNotNull(id);
        validateExistence(id);
        groupRepository.deleteById(id);
    }

    public GroupsPageResponse findAllGroups(String query, int limit, int offset){
        int safeLimit = Math.max(limit, 1);
        int safeOffset = Math.max(offset, 0);
        int pageSize = safeOffset / safeLimit;
        Pageable pageable = PageRequest.of(pageSize, safeOffset);

        Page<Group> page = query == null ? groupRepository.findAll(pageable) :
                groupRepository.findByNameContaining(query, pageable);

        List<GroupResponse> items = page.map(Mapper::mapGroupToResponse).stream().toList();

        return new GroupsPageResponse(
                items.size(),
                items
        );
    }
}
