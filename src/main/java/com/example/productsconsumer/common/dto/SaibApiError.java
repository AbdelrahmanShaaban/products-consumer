package com.example.productsconsumer.common.dto;

import lombok.Data;

import java.util.Date;

@Data
public class SaibApiError {
  private Date date;
  private String traceId;
  private String category;
  private String errorCode;
  private String descriptionEn;
  private String descriptionAr;
}
