package org.barakholka.advice;

import org.barakholka.dto.ErrorResponse;
import org.barakholka.exception.BarakhloAlreadyExistsException;
import org.barakholka.exception.BarakhloListEmptyException;
import org.barakholka.exception.BarakhloNotFoundException;
import org.barakholka.exception.DealListEmptyException;
import org.barakholka.exception.DealNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errors);
    }


    @ExceptionHandler(BarakhloNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(BarakhloNotFoundException ex) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse(500, ex.getMessage()));
    }


    @ExceptionHandler(BarakhloAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleAlreadyExists(BarakhloAlreadyExistsException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(400, ex.getMessage()));
    }


    @ExceptionHandler(BarakhloListEmptyException.class)
    public ResponseEntity<ErrorResponse> handleListEmpty(BarakhloListEmptyException ex) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse(500, ex.getMessage()));
    }

    @ExceptionHandler(DealNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleDealNotFound(DealNotFoundException ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(404, ex.getMessage()));
    }

    @ExceptionHandler(DealListEmptyException.class)
    public ResponseEntity<ErrorResponse> handleDealListEmpty(DealListEmptyException ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(404, ex.getMessage()));
    }
}
