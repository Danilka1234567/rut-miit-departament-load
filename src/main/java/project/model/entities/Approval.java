package project.model.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import project.model.entities.employees.BaseEmployee;
import project.model.entities.enums.Kind;
import project.model.entities.enums.Statuses;

import java.time.Instant;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Approval {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Kind kind;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Statuses status;

    @Column(nullable = false)
    @Setter(AccessLevel.NONE)
    @CreationTimestamp
    private Instant createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "discipline_id")
    private Discipline discipline;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    private BaseEmployee employee;

    public Approval(@NonNull Kind kind, @NonNull Statuses status, Discipline discipline) {
        this.kind = kind;
        this.status = status;
        this.discipline = discipline;
        employee = null;
    }

    public Approval(@NonNull Kind kind, @NonNull Statuses status, BaseEmployee employee){
        this.kind = kind;
        this.status = status;
        this.employee = employee;
        discipline = null;
    }
}
