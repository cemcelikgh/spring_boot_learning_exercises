package com.cemcelik.relations.dto;

import java.math.BigDecimal;
import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor 
public class HomeResponseDto {

  private Long id;

  private BigDecimal price;

  private List<RoomResponseDto> rooms;

}
