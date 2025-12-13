package com.javaexpress.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceFoundException.class)
    public ResponseEntity<ErrorAPI> handleException(ResourceFoundException ex){
        log.error("Resource not found exception {}", ex.getMessage());
        ErrorAPI errorAPI = new ErrorAPI();
        errorAPI.setLocalDateTime(LocalDateTime.now());
        errorAPI.setMessage(ex.getMessage());
        errorAPI.setError("Validation Error");
        errorAPI.setStatus(String.valueOf(HttpStatus.BAD_REQUEST));

        return new ResponseEntity<>(errorAPI, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorAPI> handleException(Exception ex){
        log.error("Internal Server Error {}", ex.getMessage());

        ErrorAPI errorAPI = new ErrorAPI();
        errorAPI.setLocalDateTime(LocalDateTime.now());
        errorAPI.setMessage(ex.getMessage());
        errorAPI.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase());

        return new ResponseEntity<>(errorAPI, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
