package project.model.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.type.SqlTypes;
import project.model.entities.employees.BaseEmployee;
import project.model.entities.enums.Kind;
import project.model.entities.enums.Status;

import java.time.Instant;
import java.util.Objects;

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
    private Status status;

    @Column(nullable = false)
    private boolean sent = false;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private ApprovalEmployeeData before;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private ApprovalEmployeeData after;

    @Column(nullable = false)
    @Setter(AccessLevel.NONE)
    @CreationTimestamp
    private Instant createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "discipline_id", nullable = true)
    private Discipline discipline;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "employee_id", nullable = true)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private BaseEmployee employee;


    public Approval(@NonNull Kind kind, @NonNull Status status,
                    Discipline discipline, BaseEmployee employee, ApprovalEmployeeData before,
                    ApprovalEmployeeData after) {
        this.kind = kind;
        this.status = status;
        this.discipline = discipline;
        this.employee = employee;
        this.after = after;
        this.before = before;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (! (obj instanceof Approval appr)) return false;

        if (id != null && appr.getId() != null)
            return id.equals(appr.getId());

        return Objects.equals(kind, appr.getKind()) && Objects.equals(status, appr.getStatus())
                && Objects.equals(before, appr.getBefore()) && Objects.equals(after, appr.getAfter())
                && Objects.equals(employee, appr.getEmployee()) && Objects.equals(discipline, appr.getDiscipline());
    }

    @Override
    public int hashCode() {
        if (id != null) {
            return Objects.hash(id);
        }

        return Objects.hash(kind, status, before, after, employee, discipline);
    }
}
