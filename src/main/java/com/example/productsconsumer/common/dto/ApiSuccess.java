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
public class ApiSuccess<T> {

  private boolean success;
  private String message;
  private T data;
  private Instant timestamp;

  public static <T> ApiSuccess<T> ok(T data) {
    return ApiSuccess.<T>builder().success(true).data(data).timestamp(Instant.now()).build();
  }

  public static <T> ApiSuccess<T> ok(T data, String message) {
    return ApiSuccess.<T>builder()
        .success(true)
        .message(message)
        .data(data)
        .timestamp(Instant.now())
        .build();
  }

  public static <T> ApiSuccess<T> okMessage(String message) {
    return ApiSuccess.<T>builder().success(true).message(message).timestamp(Instant.now()).build();
  }
}
