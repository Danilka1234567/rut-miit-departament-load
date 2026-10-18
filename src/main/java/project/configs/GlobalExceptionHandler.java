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

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponse>  handleNotFound(UserNotFoundException e){
        ErrorResponse responseBody = new ErrorResponse(
                "NOT_FOUND",
                e.getMessage(),
                e.getFields(),
                "",
                UUID.randomUUID().toString() // генериться рандомный айди,
                // нужно переписать на нормальный traceID, чтоб имело какой-то смысл
        );
        return new ResponseEntity<>(responseBody, HttpStatus.NOT_FOUND);
    }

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

    /// to-do: допилить ошибки workload_conflict и distribution_invalid
}
