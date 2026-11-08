package project.configs;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import project.model.dto.response.ErrorResponse;
import project.model.exceptions.*;

import java.util.UUID;

@RestControllerAdvice("project.controllers")
public class GlobalExceptionHandler {

    /// Возникает при не нахождении ЧЕГО УГОДНО, не только пользователя
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponse>  handleNotFound(UserNotFoundException e){
        ErrorResponse responseBody = new ErrorResponse(
                "NOT_FOUND",
                e.getMessage(),
                e.getFields(),
                "",
                UUID.randomUUID().toString() // генериться рандомный айди, просто для красоты
        );
        return new ResponseEntity<>(responseBody, HttpStatus.NOT_FOUND);
    }

    /// Неправильные даные для входа
    @ExceptionHandler(InvalidLoginDataException.class)
    public ResponseEntity<ErrorResponse> handeInvalidCredentials(InvalidLoginDataException e){
        ErrorResponse responseBody = new ErrorResponse(
                "INVALID_CREDENTIALS",
                e.getMessage(),
                e.getFields(),
                "",
                UUID.randomUUID().toString()
        );
        return new ResponseEntity<>(responseBody, HttpStatus.UNAUTHORIZED);
    }

    /// Возвращается, если пользователь делает то, на что у него нет прав
    @ExceptionHandler(NotAllowedException.class)
    public ResponseEntity<ErrorResponse> handleIllicitAccess(NotAllowedException e){
        ErrorResponse responseBody = new ErrorResponse(
                "FORBIDDEN",
                e.getMessage(),
                e.getFields(),
                "Действие: " + e.getAction(),
                UUID.randomUUID().toString()
        );

        return new ResponseEntity<>(responseBody, HttpStatus.FORBIDDEN);
    }

    /// Любые недопустимые дубликаты(например, email или phoneNumber) при создании пользователя
    @ExceptionHandler(IllegalDuplicateException.class)
    public ResponseEntity<ErrorResponse> handleDuplicates(IllegalDuplicateException e){
        ErrorResponse responseBody = new ErrorResponse(
                "DUPLICATE_CONTACT",
                e.getMessage(),
                e.getFields(),
                "",
                UUID.randomUUID().toString()
        );
        return new ResponseEntity<>(responseBody, HttpStatus.CONFLICT);
    }

    /// Любое несовпадение данных в Value Objects(неверный формат пароля или почты например)
    @ExceptionHandler(ValidationError.class)
    public ResponseEntity<ErrorResponse> handleValidationError(ValidationError e){
        ErrorResponse responseBody = new ErrorResponse(
                "VALIDATION_ERROR",
                e.getMessage(),
                e.getFields(),
                "",
                UUID.randomUUID().toString()
        );

        return new ResponseEntity<>(responseBody, HttpStatus.UNPROCESSABLE_ENTITY);
    }

    /// Если такая заявка на изменение уже была создана, но не была approved/rejected
    @ExceptionHandler(HasPendingRequestException.class)
    public ResponseEntity<ErrorResponse> handlePendingRequestError(HasPendingRequestException e){
        ErrorResponse responseBody = new ErrorResponse(
                "HAS_PENDING_REQUEST",
                e.getMessage(),
                e.getFields(),
                "",
                UUID.randomUUID().toString()
        );

        return new ResponseEntity<>(responseBody, HttpStatus.valueOf(409));
    }

    /// При возникновении привышения рабочих часов преподавателя, или если у него в списке допустимых не было такой дисциплины
    @ExceptionHandler(WorkloadConflictException.class)
    public ResponseEntity<ErrorResponse> handleWorkloadConflictError(WorkloadConflictException e){
        ErrorResponse responseBody = new ErrorResponse(
                "WORKLOAD_ERROR",
                e.getMessage(),
                e.getFields(),
                "",
                UUID.randomUUID().toString()
        );
        return new ResponseEntity<>(responseBody, HttpStatus.valueOf(409));
    }
}
