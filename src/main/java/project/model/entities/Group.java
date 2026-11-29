package project.model.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.*;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
@NoArgsConstructor
@Getter
@Setter
@Table(name = "groups")
public class Group extends BaseEntity {

    private String name;
    private int groupNumber;

    @ManyToMany(mappedBy = "groups")
    private Set<Discipline> disciplines = new HashSet<>();

    public Group(@NonNull String name, int groupNumber,
                 Set<Discipline> disciplines) {
        super();
        this.name = name;
        this.groupNumber = groupNumber;
        if (disciplines != null)
            this.disciplines = disciplines;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Group group)) return false;

        if (group.getId() != null && id != null)
            return Objects.equals(group.getId(), id);

        return  groupNumber == group.groupNumber && Objects.equals(name, group.name);
    }

    @Override
    public int hashCode() {

        if (id != null)
            return id.hashCode();

        return Objects.hash(name, groupNumber);
    }
}
