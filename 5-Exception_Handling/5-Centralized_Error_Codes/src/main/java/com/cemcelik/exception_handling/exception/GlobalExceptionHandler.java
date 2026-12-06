package com.cemcelik.exception_handling.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.cemcelik.exception_handling.dto.ErrorResponseDto;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(EmployeeNotFoundException.class)
  public ResponseEntity<ErrorResponseDto> handleEmployeeNotFoundException(EmployeeNotFoundException exception) {
    ErrorResponseDto errorResponseDto = new ErrorResponseDto(HttpStatus.NOT_FOUND.value(), exception.getMessage(), LocalDateTime.now());
    return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(errorResponseDto);
  }

}
