package com.example.productsconsumer.common.exception;


import com.example.productsconsumer.common.dto.ApiError;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.Arrays;
import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
@Order(Ordered.LOWEST_PRECEDENCE)
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidationExceptions(MethodArgumentNotValidException ex) {
        String messages =
                ex.getBindingResult().getFieldErrors().stream()
                        .map(
                                fe -> {
                                    String fieldName = fe.getField();
                                    // If field name starts with "assert", it's a method-level validation, just use
                                    // the message
                                    if (fieldName.startsWith("assert")) return fe.getDefaultMessage();
                                    // Otherwise, include the field name
                                    return String.format("%s %s", fieldName, fe.getDefaultMessage());
                                })
                        .collect(Collectors.joining(", "));
        log.warn(messages);
        return ResponseEntity.badRequest().body(ApiError.of(messages));
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiError> handleConstraintViolationException(
            ConstraintViolationException ex) {
        String messages =
                ex.getConstraintViolations().stream()
                        .map(ConstraintViolation::getMessage)
                        .collect(Collectors.joining(", "));
        log.warn(messages);
        return ResponseEntity.badRequest().body(ApiError.of(messages));
    }

    @ExceptionHandler(MissingRequestHeaderException.class)
    public ResponseEntity<ApiError> handleMissingRequestHeaderException(
            MissingRequestHeaderException ex) {
        String msg = String.format("The header '%s' is required", ex.getHeaderName());
        log.warn(msg);
        return ResponseEntity.badRequest().body(ApiError.of(msg));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiError> handleHttpMessageNotReadable(HttpMessageNotReadableException ex) {

        String msg;

        if (ex.getMessage() != null && ex.getMessage().contains("Required request body is missing")) {
            msg = "Required request body is missing";

        } else if (ex.getMessage() != null && ex.getMessage().contains("JSON parse error")) {
            msg = "Invalid JSON format";

        } else {
            Throwable cause = ex.getMostSpecificCause();
            msg = (cause != null && cause.getMessage() != null)
                    ? cause.getMessage()
                    : "Invalid JSON format or missing request body";
        }

        log.warn(msg);
        return ResponseEntity.badRequest().body(ApiError.of(msg));
    }

    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public ResponseEntity<ApiError> handleHttpMediaTypeNotSupported(
            HttpMediaTypeNotSupportedException ex) {
        String supported = ex.getSupportedMediaTypes().toString();
        String msg = String.format("Content-Type not supported. Supported types: %s", supported);
        log.warn(msg);
        return ResponseEntity.status(HttpStatus.UNSUPPORTED_MEDIA_TYPE).body(ApiError.of(msg));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGenericException(Exception ex) {
        String msg = ex.getMessage() != null ? ex.getMessage() : "Internal server error.";
        log.error(msg);
        return ResponseEntity.internalServerError().body(ApiError.of(msg));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiError> handleIllegalArgumentException(Exception ex) {
        log.warn(ex.getMessage());
        return ResponseEntity.badRequest().body(ApiError.of(ex.getMessage()));
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApiError> handleMismatchError(MethodArgumentTypeMismatchException ex) {

        String message = "Invalid value: " + ex.getValue();
        if (ex.getRequiredType() != null && ex.getRequiredType().isEnum()) {
            Object[] enumValues = ex.getRequiredType().getEnumConstants();
            message += ". Allowed values are: " + Arrays.toString(enumValues);
        }

        log.warn(message);
        return ResponseEntity.badRequest().body(ApiError.of(message));
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError> handleNotFound(ResourceNotFoundException ex) {
        log.warn(ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiError.of(ex.getMessage()));
    }
}
