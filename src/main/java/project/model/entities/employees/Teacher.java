package project.model.entities.employees;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import project.model.entities.enums.Position;
import project.model.entities.enums.UserRole;
import project.model.vo.Email;
import project.model.vo.PasswordHash;
import project.model.vo.PhoneNumber;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@DiscriminatorValue(UserRole.Values.TEACHER)
public class Teacher extends BaseEmployee {

    @Enumerated(EnumType.STRING)
    private Position position;

    @ElementCollection
    @CollectionTable(name = "professor_subjects",
            joinColumns = @JoinColumn(name = "professor_id"))
    @Column(name = "subject_name")
    private List<String> disciplines;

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
