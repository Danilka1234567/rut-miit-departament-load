package project.model.entities.enums;

import org.springframework.security.core.GrantedAuthority;
import project.model.entities.employees.*;
import project.model.vo.Email;
import project.model.vo.PasswordHash;
import project.model.vo.PhoneNumber;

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
}
