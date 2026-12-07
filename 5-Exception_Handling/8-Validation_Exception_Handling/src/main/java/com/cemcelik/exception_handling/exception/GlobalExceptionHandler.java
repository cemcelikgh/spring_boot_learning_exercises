package com.cemcelik.exception_handling.exception;

import java.time.LocalDateTime;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.cemcelik.exception_handling.dto.ErrorResponseDto;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(Exception.class) 
  public ResponseEntity<ErrorResponseDto> handleGenericException(Exception exception) {
    ErrorCode errorCode = ErrorCode.INTERNAL_SERVER_ERROR;
    ErrorResponseDto errorResponseDto = new ErrorResponseDto(
      errorCode.getHttpStatus().value(),
      errorCode.getMessage(),
      LocalDateTime.now()
    );
    return ResponseEntity
      .status(errorCode.getHttpStatus())
      .body(errorResponseDto);
  }

  @ExceptionHandler(BaseException.class)
  public ResponseEntity<ErrorResponseDto> handleBaseException(BaseException exception) {
    ErrorCode errorCode = exception.getErrorCode();
    ErrorResponseDto errorResponseDto = new ErrorResponseDto(
      errorCode.getHttpStatus().value(),
      exception.getMessage(),
      LocalDateTime.now()
    );
    return ResponseEntity
      .status(errorCode.getHttpStatus())
      .body(errorResponseDto);
  }

}
