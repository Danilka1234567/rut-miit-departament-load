package project.model.entities.employees;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import project.model.entities.Discipline;
import project.model.entities.enums.Position;
import project.model.entities.enums.UserRole;
import project.model.vo.Email;
import project.model.vo.PasswordHash;
import project.model.vo.PhoneNumber;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@DiscriminatorValue(UserRole.Values.TEACHER)
public class Teacher extends BaseEmployee {

    @Enumerated(EnumType.STRING)
    private Position position;

    @OneToMany
    @JoinColumn(name = "discipline_id")
    private List<Discipline> disciplines;

    @ManyToMany
    @JoinTable(
            name = "teachers_available_disciplines",
            joinColumns = @JoinColumn(name = "teacher_id"),
            inverseJoinColumns = @JoinColumn(name = "discipline_id")
    )
    private Set<Discipline> availableDisciplines = new HashSet<>();


    public Teacher(@NonNull String fullName, @NonNull PasswordHash passwordHash, @NonNull Email email,
                   @NonNull PhoneNumber phoneNumber, Position position) {
        super(fullName, passwordHash, email, phoneNumber);
        this.position = position;
    }

    @Override
    public UserRole getRole() {
        return UserRole.TEACHER;
    }

}
