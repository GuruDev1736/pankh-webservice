package com.fcl.pankhwebservice.Exception;

import com.fcl.pankhwebservice.DTO.ErrorResponse;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.SignatureException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLIntegrityConstraintViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // for the resource not found exception
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> resourceNotFoundException(ResourceNotFoundException e) {

        String message = e.getMessage();
        ErrorResponse apiResponse = new ErrorResponse<>("500", message);
        return new ResponseEntity<>(apiResponse, HttpStatus.OK);
    }

    // For the Validation Error management
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse<String>> handleValidation(MethodArgumentNotValidException validException) {
        String resp = validException.getBindingResult().getAllErrors().get(0).getDefaultMessage();
        return new ResponseEntity<>(new ErrorResponse<>("500", resp), HttpStatus.OK);
    }

    @ExceptionHandler(ErrorException.class)
    public ResponseEntity<ErrorResponse> InvalidCredentials(ErrorException e) {
        String message = e.getMessage();
        ErrorResponse apiResponse = new ErrorResponse("500", message);
        return new ResponseEntity<ErrorResponse>(apiResponse, HttpStatus.OK);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> InvalidPassword(IllegalArgumentException e) {
        String message = e.getMessage();
        ErrorResponse apiResponse = new ErrorResponse("500", message);
        return new ResponseEntity<ErrorResponse>(apiResponse, HttpStatus.OK);
    }

    @ExceptionHandler(SQLIntegrityConstraintViolationException.class)
    public ResponseEntity<ErrorResponse> InvalidPassword(SQLIntegrityConstraintViolationException e) {
        String message = e.getMessage();
        ErrorResponse apiResponse = new ErrorResponse("500", message);
        return new ResponseEntity<ErrorResponse>(apiResponse, HttpStatus.OK);
    }

    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<ErrorResponse> InvalidPassword(ExpiredJwtException e) {
        String message = e.getMessage();
        ErrorResponse apiResponse = new ErrorResponse("500", message);
        return new ResponseEntity<ErrorResponse>(apiResponse, HttpStatus.OK);
    }

    @ExceptionHandler({MalformedJwtException.class, SignatureException.class, UnsupportedJwtException.class})
    public ResponseEntity<ErrorResponse> handleInvalidJwtException(Exception e) {
        String message = e.getMessage();
        ErrorResponse apiResponse = new ErrorResponse("500", message);
        return new ResponseEntity<ErrorResponse>(apiResponse, HttpStatus.OK);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ErrorResponse> handleMissingParameter(Exception e) {
        String message = e.getMessage();
        ErrorResponse apiResponse = new ErrorResponse("500", message);
        return new ResponseEntity<ErrorResponse>(apiResponse, HttpStatus.OK);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErrorResponse> InvalidPassword(HttpRequestMethodNotSupportedException e) {
        String message = e.getMessage();
        ErrorResponse apiResponse = new ErrorResponse("500", message);
        return new ResponseEntity<ErrorResponse>(apiResponse, HttpStatus.OK);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> Duplicate(DataIntegrityViolationException e) {
        String rawMessage = e.getMessage();
        String userFriendlyMessage;
        if (rawMessage != null && rawMessage.contains("Duplicate entry")) {
            String conflictingValue = rawMessage.split("'")[1]; // Extract the conflicting value
            userFriendlyMessage = String.format("The value '%s' already exists. Please use a unique value and try again.", conflictingValue);
        } else {
            userFriendlyMessage = "A duplicate entry was detected. Please ensure all unique fields are distinct.";
        }
        ErrorResponse apiResponse = new ErrorResponse("500", userFriendlyMessage);
        return new ResponseEntity<ErrorResponse>(apiResponse, HttpStatus.OK);
    }
}