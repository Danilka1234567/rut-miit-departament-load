package project.model.entities.employees;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import project.model.entities.enums.UserRole;
import project.model.vo.Email;
import project.model.vo.PasswordHash;
import project.model.vo.PhoneNumber;

@Entity
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@DiscriminatorValue(UserRole.Values.ADMIN)
public class Administrator extends BaseEmployee{


    public Administrator(@NonNull String fullName,PasswordHash passwordHash, @NonNull Email email,
                         @NonNull PhoneNumber phoneNumber) {
        super(fullName, passwordHash, email, phoneNumber);
    }

    @Override
    public UserRole getRole() {
        return UserRole.ADMIN;
    }

}
