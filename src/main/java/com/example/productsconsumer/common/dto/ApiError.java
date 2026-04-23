package com.example.productsconsumer.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiError {

  private boolean success;
  private String message;
  private String errorCode;
  private Instant timestamp;

  public static ApiError of(String message, String errorCode) {
    return ApiError.builder()
        .success(false)
        .message(message)
        .errorCode(errorCode)
        .timestamp(Instant.now())
        .build();
  }

  public static ApiError of(String message) {
    return ApiError.builder().success(false).message(message).timestamp(Instant.now()).build();
  }
}
