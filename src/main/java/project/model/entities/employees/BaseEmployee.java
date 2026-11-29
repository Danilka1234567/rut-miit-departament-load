package project.model.entities.employees;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import project.model.entities.Approval;
import project.model.entities.BaseEntity;
import project.model.entities.enums.Status;
import project.model.entities.enums.UserRole;
import project.model.vo.Email;
import project.model.vo.PasswordHash;
import project.model.vo.PhoneNumber;
import project.model.vo.converters.EmailConverter;
import project.model.vo.converters.PasswordHashConverter;
import project.model.vo.converters.PhoneNumberConverter;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;


@Getter
@Entity
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Table(name = "employees")
@DiscriminatorColumn(name = "role", discriminatorType = DiscriminatorType.STRING)
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public abstract class BaseEmployee extends BaseEntity implements UserDetails {

    @Setter
    @Column(nullable = false)
    private String fullName;

    @Setter
    @EqualsAndHashCode.Include
    @Column(nullable = false, unique = true)
    @Convert(converter = EmailConverter.class)
    private Email email;

    @Setter
    @Column(nullable = false, unique = true)
    @Convert(converter = PhoneNumberConverter.class)
    private PhoneNumber phoneNumber;

    @Setter
    @Column(nullable = false)
    @Convert(converter = PasswordHashConverter.class)
    private PasswordHash passwordHash;

    @Setter
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Status status;

    @Setter
    @OneToMany(mappedBy = "employee")
    private List<Approval> approvals = new ArrayList<>();

    @Getter(AccessLevel.NONE)
    @Enumerated(EnumType.STRING)
    @Column(name = "role", insertable = false, updatable = false)
    private UserRole role;

    public BaseEmployee(){
        super();
        status = Status.APPROVED;
    }

    public BaseEmployee(@NonNull String fullName,PasswordHash passwordHash, @NonNull Email email,
                        @NonNull PhoneNumber phoneNumber){
        this();
        this.fullName = fullName;
        this.passwordHash = passwordHash;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    @Autowired
    public BaseEmployee(@NonNull Long id, @NonNull String fullName, @NonNull PasswordHash passwordHash, @NonNull Email email,
                        @NonNull PhoneNumber phoneNumber){
        this(fullName, passwordHash, email, phoneNumber);
        this.id = id;
    }

    public abstract UserRole getRole();

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(getRole());
    }

    @Override
    public String getUsername() {
        return email.getValue();
    }

    @Override
    public String getPassword() {
        return passwordHash.getValue();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

}
