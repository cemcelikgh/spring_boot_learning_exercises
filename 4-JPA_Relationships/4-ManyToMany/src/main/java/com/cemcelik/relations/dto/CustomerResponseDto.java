package com.cemcelik.relations.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor 
public class CustomerResponseDto {

  private Long id;

  private String name;

  private AddressResponseDto address;

}
