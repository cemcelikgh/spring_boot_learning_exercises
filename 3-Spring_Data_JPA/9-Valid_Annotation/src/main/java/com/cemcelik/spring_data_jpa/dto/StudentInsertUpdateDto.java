package com.cemcelik.spring_data_jpa.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor 
public class StudentInsertUpdateDto {

  @NotBlank 
  @Size(min = 2, max = 20) 
  private String firstName;

  @Size(min = 2, max = 30) 
  private String lastName;

  @NotNull 
  private LocalDate birthDate;

}
