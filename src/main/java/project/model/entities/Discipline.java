package project.model.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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
