package com.example.productsconsumer.common.exception;

import com.example.productsconsumer.common.dto.ApiError;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.FeignException;
import feign.RetryableException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.ConnectException;
import java.net.SocketTimeoutException;

@Slf4j
@RestControllerAdvice
@Order(Ordered.LOWEST_PRECEDENCE - 1)
@RequiredArgsConstructor
public class FeignExceptionsHandler {

    private final ObjectMapper mapper;

    @ExceptionHandler(RetryableException.class)
    public ResponseEntity<ApiError> handleRetryableException(RetryableException ex) {
        String msg = "external service is unreachable. Please try again later.";
        if (ex.getCause() instanceof ConnectException)
            msg = "Failed to connect to external service. It may be down or unreachable";
        else if (ex.getCause() instanceof SocketTimeoutException)
            msg = "Connection to external service timed out.";

        log.error(msg);
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(ApiError.of(msg));
    }

    @ExceptionHandler(FeignException.ServiceUnavailable.class)
    public ResponseEntity<ApiError> handleServiceUnavailableException(
            FeignException.ServiceUnavailable ex) {
        String msg = "external service is unavailable.";
        log.error(msg);
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(ApiError.of(msg));
    }

    @ExceptionHandler(FeignException.Unauthorized.class)
    public ResponseEntity<ApiError> handleUnauthorizedException(FeignException.Unauthorized ex) {
        String msg =
                "Unauthorized access to external service. Ensure the appropriate token is provided.";
        log.warn(msg);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ApiError.of(msg));
    }

    @ExceptionHandler(FeignException.Forbidden.class)
    public ResponseEntity<ApiError> handleForbiddenException(FeignException.Forbidden ex) {
        String msg = "Forbidden access to external service. Ensure the appropriate token is provided.";
        log.warn(msg);
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(ApiError.of(msg));
    }

    @ExceptionHandler(FeignException.InternalServerError.class)
    public ResponseEntity<ApiError> handleException(FeignException.InternalServerError ex) {
        String msg = "external service error. Ensure the appropriate token is provided.";
        log.error(msg);
        return ResponseEntity.status(ex.status()).body(ApiError.of(msg));
    }

}
