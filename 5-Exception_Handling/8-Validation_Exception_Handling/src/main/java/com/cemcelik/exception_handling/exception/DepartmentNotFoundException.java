package com.cemcelik.exception_handling.exception;

public class DepartmentNotFoundException extends BaseException {

  public DepartmentNotFoundException(ErrorCode errorCode, String message) {
    super(errorCode, message);
  }
  
}
