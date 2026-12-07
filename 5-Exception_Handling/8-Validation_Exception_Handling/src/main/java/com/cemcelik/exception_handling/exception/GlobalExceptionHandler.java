package com.cemcelik.exception_handling.exception;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.cemcelik.exception_handling.dto.ErrorResponseDto;

import lombok.extern.slf4j.Slf4j;

@RestControllerAdvice
@Slf4j 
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
    log.error("Dâhilî bir hata oluştu.");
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

  @ExceptionHandler(MethodArgumentNotValidException.class) 
  public ResponseEntity<ErrorResponseDto> handleValidationException(MethodArgumentNotValidException exception) {
    List<FieldError> fieldErrors = exception.getBindingResult().getFieldErrors();
    StringBuilder message = new StringBuilder();
    for (FieldError fieldError : fieldErrors) {
      if (message.length() > 0) {
        message.append(", ");
      }
      message.append(fieldError.getDefaultMessage());
    }
    ErrorCode errorCode = ErrorCode.INVALID_REQUEST;
    ErrorResponseDto errorResponseDto = new ErrorResponseDto(
      errorCode.getHttpStatus().value(),
      message.toString(),
      LocalDateTime.now()
    );
    return ResponseEntity
      .status(errorCode.getHttpStatus())
      .body(errorResponseDto);
  }

}
