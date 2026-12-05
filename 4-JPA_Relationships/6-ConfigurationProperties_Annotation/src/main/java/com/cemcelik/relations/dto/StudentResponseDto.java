package com.cemcelik.relations.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor 
public class StudentResponseDto {

  private Long id;

  private String fullName;

  private LocalDate birthDate;

  private List<CourseResponseDto> courses;

}
