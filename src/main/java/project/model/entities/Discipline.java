package project.model.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import project.model.entities.employees.Teacher;
import project.model.vo.Semester;
import project.model.vo.converters.SemesterConverter;

import java.util.*;

@Entity
@NoArgsConstructor
@Getter
@Setter
@Table(name = "disciplines")
public class Discipline extends BaseEntity{

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    @Convert(converter = SemesterConverter.class)
    private Semester semester;

    @Column(nullable = false)
    private int lectureHours;

    @Column(nullable = false)
    private int practiceHours;

    @Column(nullable = false)
    private int labHours;

    @OneToMany(mappedBy = "discipline", cascade = CascadeType.REMOVE, orphanRemoval = false)
    private List<Approval> approvals = new ArrayList<>();

    @ManyToOne()
    @JoinColumn(name = "teacher_id", nullable = true)
    private Teacher teacher;

    @ManyToMany(mappedBy = "availableDisciplines")
    private Set<Teacher> availableTeachers = new HashSet<>();

    @ManyToMany()
    @JoinTable(
            name = "discipline_group",
            joinColumns = @JoinColumn(name = "discipline_id"),
            inverseJoinColumns = @JoinColumn(name = "group_id")
    )
    private Set<Group> groups = new HashSet<>();


    public Discipline(String name, Semester semester, int lectureHours, int practiceHours, int labHours) {
        this.name = name;
        this.semester = semester;
        this.lectureHours = lectureHours;
        this.practiceHours = practiceHours;
        this.labHours = labHours;
    }

    public int getTotalHours(){
        return lectureHours + practiceHours + labHours;
    }

    public void addGroup(Group group){
        groups.add(group);
        group.getDisciplines().add(this);
    }

    public void removeGroup(Group group){
        groups.remove(group);
        group.getDisciplines().remove(this);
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
