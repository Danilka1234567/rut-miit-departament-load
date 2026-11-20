package project.model.entities.enums;

import org.springframework.security.core.GrantedAuthority;
import project.model.entities.employees.*;
import project.model.vo.Email;
import project.model.vo.PasswordHash;
import project.model.vo.PhoneNumber;

import java.util.List;

public enum UserRole implements ParseableEnum, GrantedAuthority {

    DEAN(Values.DEAN){
        @Override
        public BaseEmployee create(String fullName, Email email, PasswordHash passwordHash, PhoneNumber phoneNumber, Position position) {
            return new HeadOfDepartment(
                    fullName,
                    passwordHash,
                    email,
                    phoneNumber
            );
        }
    },
    TEACHER(Values.TEACHER){
        @Override
        public BaseEmployee create(String fullName, Email email, PasswordHash passwordHash, PhoneNumber phoneNumber, Position position) {
            return new Teacher(
                    fullName,
                    passwordHash,
                    email,
                    phoneNumber,
                    position
            );
        }
    },
    ADMIN(Values.ADMIN){
        @Override
        public BaseEmployee create(String fullName, Email email, PasswordHash passwordHash, PhoneNumber phoneNumber, Position position) {
            return new Administrator(
                    fullName,
                    passwordHash,
                    email,
                    phoneNumber
            );
        }
    },
    UMR(Values.UMR){
        @Override
        public BaseEmployee create(String fullName, Email email, PasswordHash passwordHash, PhoneNumber phoneNumber, Position position) {
            return new Methodologist(
                    fullName,
                    passwordHash,
                    email,
                    phoneNumber
            );
        }
    };

    UserRole(String value) {

    }

    public abstract BaseEmployee create(String fullName, Email email, PasswordHash passwordHash,
                                        PhoneNumber phoneNumber, Position position);

    public BaseEmployee create(Long id, String fullName, Email email, PasswordHash passwordHash,
                                        PhoneNumber phoneNumber, Position position){
        BaseEmployee employee = create(fullName, email, passwordHash, phoneNumber, position);
        employee.setId(id);
        return employee;
    }

    @Override
    public String getAuthority() {
        return "ROLE_" + name();
    }

    public List<Kind> getAvailableApprovalKinds(){
        return switch (UserRole.fromString(name())){
            case DEAN -> List.of(Kind.USER_CREATE, Kind.USER_DELETE, Kind.USER_UPDATE, Kind.AVAILABLE_DISCIPLINE_CHANGE);
            case UMR -> List.of(Kind.DISCIPLINE_UPDATE, Kind.DISCIPLINE_CREATE, Kind.DISCIPLINE_DELETE);
            default -> List.of();
        };
    }

    public static class Values{
        public final static String TEACHER = "TEACHER";
        public final static String DEAN = "DEAN";
        public final static String ADMIN = "ADMIN";
        public final static String UMR = "UMR";
    }

    public static UserRole fromString(String value){
        return ParseableEnum.fromString(
                UserRole.class,
                value,
                "role",
                "Такой роли не существует!",
                "Введите новую роль"
        );
    }

    public static UserRole fromKind(Kind approvalKind){
        return switch (approvalKind){
            case USER_CREATE, USER_UPDATE, USER_DELETE, AVAILABLE_DISCIPLINE_CHANGE -> DEAN;
            case DISCIPLINE_UPDATE, DISCIPLINE_CREATE, DISCIPLINE_DELETE -> UMR;
        };
    }
}
