package com.github.paintxd.crudprogic.handler;

import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.github.paintxd.crudprogic.exception.DuplicatedEmailException;
import com.github.paintxd.crudprogic.exception.NotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private record ExceptionMessage(String status, String message) {}

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ExceptionMessage> handleNotFoundException(NotFoundException ex) {
        var response = new ExceptionMessage("404", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(DuplicatedEmailException.class)
    public ResponseEntity<ExceptionMessage> handleDuplicatedEmailException(DuplicatedEmailException ex) {
        var response = new ExceptionMessage("400", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ExceptionMessage> handleFormConstraints(MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult().getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        var response = new ExceptionMessage("400", message);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}
