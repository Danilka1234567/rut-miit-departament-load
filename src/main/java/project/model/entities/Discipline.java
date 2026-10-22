package project.model.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import project.model.entities.employees.Teacher;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@NoArgsConstructor
@Getter
@Setter
public class Discipline extends BaseEntity{

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private int semester;

    @Column(nullable = false)
    private int lectureHours;

    @Column(nullable = false)
    private int practiceHours;

    @Column(nullable = false)
    private int labHours;

    @OneToMany(mappedBy = "discipline", cascade = CascadeType.REMOVE, orphanRemoval = true)
    private List<Approval> approvals = new ArrayList<>();

    @ManyToOne()
    private Teacher teacher;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "discipline_groups")
    @Column(name = "group_name")
    private List<String> groups;

    @Autowired
    public Discipline(String name, int semester, int lectureHours, int practiceHours, int labHours) {
        this.name = name;
        this.semester = semester;
        this.lectureHours = lectureHours;
        this.practiceHours = practiceHours;
        this.labHours = labHours;
    }

    public int getTotalHours(){
        return lectureHours + practiceHours + labHours;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if ( ! (obj instanceof Discipline discipline)) return false;

        if (discipline.getId() != null && getId() != null)
            return Objects.equals(discipline.getId(), getId());

        return Objects.equals(name, discipline.getName()) && Objects.equals(semester, discipline.getSemester());
    }

    @Override
    public int hashCode() {
        if( getId() != null)
            return Objects.hash(getId());

        return Objects.hash(name, semester);
    }
}
