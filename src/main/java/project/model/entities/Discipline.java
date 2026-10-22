package project.model.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import project.model.entities.employees.Teacher;

import java.util.ArrayList;
import java.util.List;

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

}
