package com.kinna.demo.exception;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.kinna.demo.dto.WebResponse;

import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<WebResponse<Object>> handleNotFound(NotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(WebResponse.builder()
                .status("Fail")
                .message(e.getMessage())
                .data(null)
                .build());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<WebResponse<List<String>>> handleMethodArgumentNotValid(MethodArgumentNotValidException e) {
        List<String> errors = e.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .toList();

        return ResponseEntity.badRequest().body(WebResponse.<List<String>>builder()
                .status("Fail")
                .message("Validasi input gagal")
                .data(errors)
                .build());
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<WebResponse<List<String>>> handleConstraintViolation(ConstraintViolationException e) {
        List<String> errors = e.getConstraintViolations()
                .stream()
                .map(violation -> violation.getPropertyPath() + ": " + violation.getMessage())
                .toList();

        return ResponseEntity.badRequest().body(WebResponse.<List<String>>builder()
                .status("Fail")
                .message("Validasi input gagal")
                .data(errors)
                .build());
    }

    @ExceptionHandler(ValidasiException.class)
    public ResponseEntity<WebResponse<Object>> handleValidasi(ValidasiException e) {
        return ResponseEntity.badRequest().body(WebResponse.<Object>builder()
                .status("Fail")
                .message(e.getMessage())
                .data(null)
                .build());
    }

    @ExceptionHandler(ObjectOptimisticLockingFailureException.class)
    public ResponseEntity<WebResponse<Object>> handleOptimisticLockingFailure(ObjectOptimisticLockingFailureException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(WebResponse.builder()
                .status("Error")
                .message("Data telah diubah oleh user lain. Silakan refresh dan coba lagi.")
                .data(null)
                .build());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<WebResponse<Object>> handleException(Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(WebResponse.builder()
                .status("Error")
                .message(e.getMessage())
                .data(null)
                .build());
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<WebResponse<Object>> handleRuntimeException(RuntimeException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(WebResponse.builder()
                .status("Fail")
                .message(e.getMessage())
                .data(null)
                .build());
    }
}
