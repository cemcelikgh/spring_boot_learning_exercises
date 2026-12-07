package com.cemcelik.exception_handling.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
public class EmployeeCreateDto {

  @NotBlank(message = "Çalışan adı boş bırakılamaz") 
  @Size(min = 2, max = 20, message = "Çalışan adı 2 ile 25 harf uzunluğuca olmalıdır") 
  private String fullName;

  @NotNull(message = "Departman numarası boş olamaz") 
  @Positive(message = "Departman numarası pozisitif sayı olmalıdır") 
  private Long departmentId;

}
