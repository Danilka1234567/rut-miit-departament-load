package project.model.entities;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import project.model.entities.enums.Statuses;
import project.model.entities.enums.UserRole;
import project.model.vo.Email;
import project.model.vo.PasswordHash;
import project.model.vo.PhoneNumber;
import project.model.vo.converters.EmailConverter;
import project.model.vo.converters.PasswordHashConverter;

import java.util.Collection;
import java.util.List;


@Getter
@Entity
@Table(name = "employees")
@DiscriminatorColumn(name = "role", discriminatorType = DiscriminatorType.STRING)
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public abstract class BaseEmployee implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Column(nullable = false)
    private String fullName;

    @Setter
    @Column(nullable = false, unique = true)
    @Convert(converter = EmailConverter.class)
    private Email email;

    @Setter
    @Column(nullable = false, unique = true)
    @Convert(converter = PhoneNumber.class)
    private PhoneNumber phoneNumber;

    @Setter
    @Column(nullable = false)
    @Convert(converter = PasswordHashConverter.class)
    private PasswordHash passwordHash;

    @Setter
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Statuses status;

    public BaseEmployee(){
        status = Statuses.ACTIVE;
    }

    public BaseEmployee(@NonNull String fullName, @NonNull PasswordHash passwordHash, @NonNull Email email,
                        @NonNull PhoneNumber phoneNumber){
        super();
        this.fullName = fullName;
        this.passwordHash = passwordHash;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(getRole().name()));
    }

    public abstract UserRole getRole();

    public void setId(@NonNull Long id){
        if (this.id != null)
            throw new IllegalArgumentException(
                    "Уже установленный айди нельзя поменять!"
            );
        this.id = id;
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
