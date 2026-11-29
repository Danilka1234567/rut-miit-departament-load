package project.controllers;


import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import project.model.dto.request.GroupRequest;
import project.model.dto.response.GroupResponse;
import project.model.dto.response.GroupsPageResponse;
import project.model.entities.enums.UserRole;
import project.model.services.GroupService;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/groups")
@PreAuthorize("hasRole('" + UserRole.Values.UMR + "')")
public class GroupController {

    private final GroupService groupService;

    @PutMapping
    public ResponseEntity<Void> save(@RequestBody GroupRequest request){
        groupService.save(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable Long id, @RequestBody GroupRequest request){
        groupService.update(id, request);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        groupService.remove(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping
    public ResponseEntity<GroupsPageResponse> search(
            @RequestParam(required = false) String q,
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(defaultValue = "0") int offset
    ){
        GroupsPageResponse responseBody = groupService.findAllGroups(
                q, limit, offset
        );

        return ResponseEntity.ok(responseBody);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GroupResponse> search(@PathVariable Long id){
        GroupResponse responseBody = groupService.getGroupResponse(id);
        return ResponseEntity.ok(responseBody);
    }
}
