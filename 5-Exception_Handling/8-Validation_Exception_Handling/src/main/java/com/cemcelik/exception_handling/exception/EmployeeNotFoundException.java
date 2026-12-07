package com.cemcelik.exception_handling.exception;

public class EmployeeNotFoundException extends BaseException {

  public EmployeeNotFoundException(ErrorCode errorCode, String message) {
    super(errorCode, message);
  }

}
