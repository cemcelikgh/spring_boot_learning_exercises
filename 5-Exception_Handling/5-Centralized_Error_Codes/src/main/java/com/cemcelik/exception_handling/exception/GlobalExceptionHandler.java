package com.cemcelik.exception_handling.exception;

import java.time.LocalDateTime;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.cemcelik.exception_handling.dto.ErrorResponseDto;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(EmployeeNotFoundException.class)
  public ResponseEntity<ErrorResponseDto> handleEmployeeNotFoundException(EmployeeNotFoundException exception) {
    ErrorCode errorCode = exception.getErrorCode();
    ErrorResponseDto errorResponseDto = new ErrorResponseDto(errorCode.getHttpStatus().value(), errorCode.getMessage(), LocalDateTime.now());
    return ResponseEntity
            .status(errorCode.getHttpStatus())
            .body(errorResponseDto);
  }

}
