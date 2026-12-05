package com.cemcelik.relations.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cemcelik.relations.dto.CityResponseDto;
import com.cemcelik.relations.service.CityService;

@RestController 
public class CityController {

  private final CityService cityService;

  public CityController(CityService cityService) {
    this.cityService = cityService;
  }

  @GetMapping("/city") 
  public ResponseEntity<CityResponseDto> showCityInfo() {
    return ResponseEntity.ok(cityService.showCityInfo());
  }

}
