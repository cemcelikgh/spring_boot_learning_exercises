package com.cemcelik.spring_data_jpa.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice 
public class GlobalExceptionHandler {
  @ExceptionHandler(Exception.class) 
  public ResponseEntity<String> handleException(Exception exception) {
    return new ResponseEntity<>("Bir hata oluştu, lütfen tekrar deneyin.", HttpStatus.INTERNAL_SERVER_ERROR);
  }
}
