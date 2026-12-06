package com.cemcelik.exception_handling.dto;

import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
public class EmployeeResponseDto {

  private Long id;

  private String fullName;

  private DepartmentResponseDto department;

}
