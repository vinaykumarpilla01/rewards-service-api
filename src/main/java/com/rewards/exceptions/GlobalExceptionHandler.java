package com.rewards.exceptions;

import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    /* * This class is used to handle all the exceptions that are thrown by the application. It is annotated with @RestControllerAdvice which is a combination of @ControllerAdvice and @ResponseBody. It allows us to handle exceptions globally and return a response body.
     */

// validation exception handler for MethodArgumentNotValidException.class

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return ResponseEntity.badRequest().body(errors);
    }

    // exception handler for ResourceNotFoundException.class
    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<CustomErrorMessage> handleResourceNotFoundException(CustomerNotFoundException ex) {
        CustomErrorMessage errorMessage = new CustomErrorMessage(ex.getMessage(), HttpStatus.NOT_FOUND.value(), java.time.LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorMessage);

    }

    // exception handler for IllegalArgumentException.class
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<CustomErrorMessage> handleIllegalArgumentException(IllegalArgumentException ex) {
        CustomErrorMessage errorMessage = new CustomErrorMessage(ex.getMessage(), HttpStatus.BAD_REQUEST.value(), java.time.LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorMessage);
    }

    // exception handler for NullPointerException.class
    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<CustomErrorMessage> handleNullPointerException(NullPointerException ex) {
        CustomErrorMessage errorMessage = new CustomErrorMessage(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.value(), java.time.LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorMessage);
    }

    // exception handler for ConstraintViolationException.class
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<CustomErrorMessage> handleConstraintViolationException(ConstraintViolationException ex) {
        CustomErrorMessage errorMessage = new CustomErrorMessage(ex.getMessage(), HttpStatus.BAD_REQUEST.value(), java.time.LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorMessage);
    }


    //default exception handler for all other exceptions
    @ExceptionHandler(Exception.class)
    public ResponseEntity<CustomErrorMessage> handleAllExceptions(Exception ex) {
        CustomErrorMessage errorMessage = new CustomErrorMessage(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.value(), java.time.LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorMessage);
    }


}
