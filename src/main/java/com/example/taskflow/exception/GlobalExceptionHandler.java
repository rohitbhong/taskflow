package com.example.taskflow.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.taskflow.dto.response.ErrorResponse;
import com.example.taskflow.dto.response.ValidationErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleDuplicateEmail(EmailAlreadyExistsException ex){

        ErrorResponse error=new ErrorResponse(409, ex.getMessage(),LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    @ExceptionHandler(ResourceNotfoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourceNotfoundException ex){

        ErrorResponse error=new ErrorResponse(404,ex.getMessage() , LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationErrorResponse>handleValidation(MethodArgumentNotValidException ex){
        Map<String,String> errors=new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error->{
            errors.put(error.getField(),error.getDefaultMessage());

        });

        ValidationErrorResponse response=new ValidationErrorResponse(
            400,
            "validationFailed",
             errors,
             LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(InvalidTaskException.class)
    public ResponseEntity<ErrorResponse> handleInvalidTask(InvalidTaskException ex){

        ErrorResponse error=new ErrorResponse(
            400,
            ex.getMessage(),
            LocalDateTime.now());

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(AccessDeniedException.class)
public ResponseEntity<ErrorResponse> handleAccessDenied(
        AccessDeniedException ex) {

    ErrorResponse error = new ErrorResponse(
        403,
        ex.getMessage(),
        LocalDateTime.now()
    );

    return ResponseEntity.status(HttpStatus.FORBIDDEN)
            .body(error);
}

}
