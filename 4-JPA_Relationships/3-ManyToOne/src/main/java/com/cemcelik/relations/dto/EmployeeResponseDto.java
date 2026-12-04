package com.cemcelik.relations.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor 
public class EmployeeResponseDto {

  private Long id;

  private String fullName;

  private DepartmentResponseDto department;

}
