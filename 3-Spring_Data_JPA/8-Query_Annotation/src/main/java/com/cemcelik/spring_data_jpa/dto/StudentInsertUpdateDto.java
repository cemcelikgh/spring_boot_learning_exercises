package com.cemcelik.spring_data_jpa.dto;

import java.time.LocalDate;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor 
public class StudentInsertUpdateDto {

  private String firstName;

  private String lastName;

  private LocalDate birthDate;

}
