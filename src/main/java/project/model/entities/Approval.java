package project.model.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import project.model.dto.PendingEmployeeData;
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
    private boolean sent = false;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private PendingEmployeeData before;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private PendingEmployeeData after;

    @Column(nullable = false)
    @Setter(AccessLevel.NONE)
    @CreationTimestamp
    private Instant createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "discipline_id", nullable = true)
    private Discipline discipline;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = true)
    private BaseEmployee employee;

    public Approval(@NonNull Kind kind, @NonNull Statuses status,
                    Discipline discipline, BaseEmployee employee, PendingEmployeeData before,
                    PendingEmployeeData after) {
        this.kind = kind;
        this.status = status;
        this.discipline = discipline;
        this.employee = employee;
        this.after = after;
        this.before = before;
    }
}
