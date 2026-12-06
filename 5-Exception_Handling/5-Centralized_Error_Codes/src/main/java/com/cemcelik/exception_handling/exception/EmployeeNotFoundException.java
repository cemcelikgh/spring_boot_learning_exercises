package com.cemcelik.exception_handling.exception;

public class EmployeeNotFoundException extends RuntimeException {

  public EmployeeNotFoundException(String message) {
    super(message);
  }

}
