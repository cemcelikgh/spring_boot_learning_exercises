package com.cemcelik.relations.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.cemcelik.relations.dto.HomeResponseDto;
import com.cemcelik.relations.service.HomeService;

@RestController 
public class HomeController {

  private final HomeService homeService;

  public HomeController(HomeService homeService) {
    this.homeService = homeService;
  }

  @GetMapping("/homes/{id}") 
  public ResponseEntity<HomeResponseDto> findHomeById(@PathVariable Long id) {
    HomeResponseDto homeResponseDto = homeService.findHomeById(id);
    if (homeResponseDto == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(homeResponseDto);
  }
}
