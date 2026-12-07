package com.cemcelik.exception_handling.exception;

import org.springframework.http.HttpStatus;

import lombok.Getter;

@Getter 
public enum ErrorCode {

  EMPLOYEE_NOT_FOUND(HttpStatus.NOT_FOUND, "Çalışan bulunamadı."),
  INVALID_REQUEST(HttpStatus.BAD_REQUEST, "Geçersiz sorgu istendi."),
  INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "Sunucuda problem var.");

  private final HttpStatus httpStatus;
  private final String message;

  ErrorCode(HttpStatus httpStatus, String message) {
    this.httpStatus = httpStatus;
    this.message = message;
  }

}
