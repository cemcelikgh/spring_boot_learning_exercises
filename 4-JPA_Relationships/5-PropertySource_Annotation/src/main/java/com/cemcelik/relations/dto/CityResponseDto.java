package com.cemcelik.relations.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor 
public class CityResponseDto {

  private String name;

  private String region;

  private int areaKm2;

  private int licensePlateCode;

}
